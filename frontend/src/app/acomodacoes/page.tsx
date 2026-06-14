"use client";

import { useEffect, useState } from "react";

import { api } from "@/lib/api";
import type { Acomodacao } from "@/lib/types";
import { Badge, Carregando, PageHeader } from "@/components/ui";

export default function PaginaAcomodacoes() {
  const [lista, setLista] = useState<Acomodacao[] | null>(null);
  const [erro, setErro] = useState<string | null>(null);

  useEffect(() => {
    api.acomodacoes.listar().then(setLista).catch((e) => setErro(e.message));
  }, []);

  return (
    <>
      <PageHeader
        titulo="Acomodações"
        descricao="Catálogo construído pelas classes Diretoras (padrão de projeto Builder)."
      />

      {erro ? <div className="alerta falha">{erro}</div> : null}

      <div className="painel">
        {!lista && !erro ? <Carregando /> : null}
        {lista ? (
          <table className="tabela">
            <thead>
              <tr>
                <th>Acomodação</th>
                <th>Cama solteiro</th>
                <th>Cama casal</th>
                <th>Suíte</th>
                <th>Climatização</th>
                <th>Garagem</th>
              </tr>
            </thead>
            <tbody>
              {lista.map((a) => (
                <tr key={a.id}>
                  <td>{a.descricao}</td>
                  <td>{a.camaSolteiro}</td>
                  <td>{a.camaCasal}</td>
                  <td>{a.suite}</td>
                  <td>
                    {a.climatizacao ? (
                      <Badge cor="verde">Sim</Badge>
                    ) : (
                      <Badge cor="cinza">Não</Badge>
                    )}
                  </td>
                  <td>{a.garagem}</td>
                </tr>
              ))}
            </tbody>
          </table>
        ) : null}
      </div>
    </>
  );
}
