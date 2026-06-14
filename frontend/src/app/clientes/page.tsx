"use client";

import { useEffect, useState } from "react";
import Link from "next/link";

import { api } from "@/lib/api";
import type { ClienteResumo } from "@/lib/types";
import { dataBR } from "@/lib/format";
import { Carregando, PageHeader, Vazio } from "@/components/ui";

export default function PaginaClientes() {
  const [titulares, setTitulares] = useState<ClienteResumo[] | null>(null);
  const [erro, setErro] = useState<string | null>(null);

  useEffect(() => {
    api.clientes
      .listarTitulares()
      .then(setTitulares)
      .catch((e) => setErro(e.message));
  }, []);

  return (
    <>
      <PageHeader
        titulo="Clientes"
        descricao="Titulares cadastrados e seus dependentes."
        acao={
          <Link className="btn" href="/clientes/novo">
            + Novo titular
          </Link>
        }
      />

      {erro ? <div className="alerta falha">{erro}</div> : null}

      <div className="painel">
        {!titulares && !erro ? <Carregando /> : null}

        {titulares && titulares.length === 0 ? (
          <Vazio texto="Nenhum titular cadastrado ainda." />
        ) : null}

        {titulares && titulares.length > 0 ? (
          <table className="tabela">
            <thead>
              <tr>
                <th>Nome</th>
                <th>Nome social</th>
                <th>Nascimento</th>
                <th>Dependentes</th>
              </tr>
            </thead>
            <tbody>
              {titulares.map((t) => (
                <tr key={t.id}>
                  <td>
                    <Link className="linha-link" href={`/clientes/${t.id}`}>
                      {t.nome}
                    </Link>
                  </td>
                  <td>{t.nomeSocial || "—"}</td>
                  <td>{dataBR(t.dataNascimento)}</td>
                  <td>{t.quantidadeDependentes}</td>
                </tr>
              ))}
            </tbody>
          </table>
        ) : null}
      </div>
    </>
  );
}
