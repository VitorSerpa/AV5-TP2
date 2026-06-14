"use client";

import { useEffect, useState } from "react";
import Link from "next/link";

import { api } from "@/lib/api";
import type { Dashboard } from "@/lib/types";
import { dataBR } from "@/lib/format";
import { Carregando, PageHeader, Vazio } from "@/components/ui";

const cartoes = [
  { chave: "totalTitulares", rotulo: "Titulares" },
  { chave: "totalClientes", rotulo: "Clientes (total)" },
  { chave: "totalAcomodacoes", rotulo: "Tipos de acomodação" },
  { chave: "hospedesAcomodados", rotulo: "Hóspedes acomodados" },
] as const;

export default function PaginaPainel() {
  const [dados, setDados] = useState<Dashboard | null>(null);
  const [erro, setErro] = useState<string | null>(null);

  useEffect(() => {
    api
      .dashboard()
      .then(setDados)
      .catch((e) => setErro(e.message));
  }, []);

  return (
    <>
      <PageHeader
        titulo="Painel"
        descricao="Visão geral do resort Atlantis."
        acao={
          <Link className="btn" href="/hospedagens/nova">
            + Registrar hospedagem
          </Link>
        }
      />

      {erro ? <div className="alerta falha">{erro}</div> : null}
      {!dados && !erro ? <Carregando /> : null}

      {dados ? (
        <>
          <section className="estatisticas">
            {cartoes.map((c) => (
              <div className="stat" key={c.chave}>
                <div className="valor">{dados[c.chave]}</div>
                <div className="rotulo">{c.rotulo}</div>
              </div>
            ))}
          </section>

          <div className="painel">
            <div className="painel-cabecalho">
              <h2>Hóspedes atualmente acomodados</h2>
              <Link className="btn fantasma pequeno" href="/hospedagens">
                Ver todas
              </Link>
            </div>

            {dados.hospedagensAtivas.length === 0 ? (
              <Vazio texto="Nenhum hóspede acomodado no momento." />
            ) : (
              <table className="tabela">
                <thead>
                  <tr>
                    <th>Hóspede</th>
                    <th>Acomodação</th>
                    <th>Entrada</th>
                  </tr>
                </thead>
                <tbody>
                  {dados.hospedagensAtivas.map((h) => (
                    <tr key={h.id}>
                      <td>{h.clienteNome}</td>
                      <td>{h.acomodacaoDescricao}</td>
                      <td>{dataBR(h.dataEntrada)}</td>
                    </tr>
                  ))}
                </tbody>
              </table>
            )}
          </div>
        </>
      ) : null}
    </>
  );
}
