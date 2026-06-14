"use client";

import { useEffect, useState } from "react";
import Link from "next/link";

import { api } from "@/lib/api";
import type { Hospedagem } from "@/lib/types";
import { dataBR } from "@/lib/format";
import { Badge, Carregando, PageHeader, Vazio } from "@/components/ui";

export default function PaginaHospedagens() {
  const [lista, setLista] = useState<Hospedagem[] | null>(null);
  const [erro, setErro] = useState<string | null>(null);
  const [aviso, setAviso] = useState<string | null>(null);

  const carregar = () =>
    api.hospedagens.listar().then(setLista).catch((e) => setErro(e.message));

  useEffect(() => {
    carregar();
  }, []);

  async function encerrar(id: number) {
    if (!confirm("Realizar check-out deste hóspede?")) return;
    try {
      await api.hospedagens.encerrar(id);
      setAviso("Check-out realizado.");
      carregar();
    } catch (err) {
      setErro((err as Error).message);
    }
  }

  const ativas = lista?.filter((h) => h.ativa) ?? [];

  return (
    <>
      <PageHeader
        titulo="Hospedagens"
        descricao="Controle de hospedagem: quais hóspedes estão acomodados e onde."
        acao={
          <Link className="btn" href="/hospedagens/nova">
            + Registrar hospedagem
          </Link>
        }
      />

      {aviso ? <div className="alerta sucesso">{aviso}</div> : null}
      {erro ? <div className="alerta falha">{erro}</div> : null}

      <div className="painel">
        <h2>Hóspedes acomodados</h2>
        {!lista && !erro ? <Carregando /> : null}
        {lista && ativas.length === 0 ? <Vazio texto="Nenhum hóspede acomodado no momento." /> : null}
        {ativas.length > 0 ? (
          <table className="tabela">
            <thead>
              <tr>
                <th>Hóspede</th>
                <th>Acomodação</th>
                <th>Entrada</th>
                <th></th>
              </tr>
            </thead>
            <tbody>
              {ativas.map((h) => (
                <tr key={h.id}>
                  <td>{h.clienteNome}</td>
                  <td>{h.acomodacaoDescricao}</td>
                  <td>{dataBR(h.dataEntrada)}</td>
                  <td style={{ textAlign: "right" }}>
                    <button className="btn fantasma pequeno" onClick={() => encerrar(h.id)}>
                      Check-out
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        ) : null}
      </div>

      {lista && lista.length > 0 ? (
        <div className="painel">
          <h2>Histórico</h2>
          <table className="tabela">
            <thead>
              <tr>
                <th>Hóspede</th>
                <th>Acomodação</th>
                <th>Entrada</th>
                <th>Saída</th>
                <th>Situação</th>
              </tr>
            </thead>
            <tbody>
              {lista.map((h) => (
                <tr key={h.id}>
                  <td>{h.clienteNome}</td>
                  <td>{h.acomodacaoDescricao}</td>
                  <td>{dataBR(h.dataEntrada)}</td>
                  <td>{dataBR(h.dataSaida)}</td>
                  <td>
                    {h.ativa ? (
                      <Badge cor="verde">Acomodado</Badge>
                    ) : (
                      <Badge cor="cinza">Encerrada</Badge>
                    )}
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      ) : null}
    </>
  );
}
