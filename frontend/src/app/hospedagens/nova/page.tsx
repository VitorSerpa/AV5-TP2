"use client";

import { useEffect, useState } from "react";
import { useRouter } from "next/navigation";
import Link from "next/link";

import { api } from "@/lib/api";
import type { Acomodacao, ClienteResumo, HospedagemInput } from "@/lib/types";
import { PageHeader } from "@/components/ui";

export default function NovaHospedagem() {
  const router = useRouter();

  const [clientes, setClientes] = useState<ClienteResumo[]>([]);
  const [acomodacoes, setAcomodacoes] = useState<Acomodacao[]>([]);
  const [form, setForm] = useState<HospedagemInput>({ clienteId: 0, acomodacaoId: 0, dataEntrada: "" });
  const [erro, setErro] = useState<string | null>(null);
  const [enviando, setEnviando] = useState(false);

  useEffect(() => {
    Promise.all([api.clientes.listarTodos(), api.acomodacoes.listar()])
      .then(([cs, as]) => {
        setClientes(cs);
        setAcomodacoes(as);
      })
      .catch((e) => setErro(e.message));
  }, []);

  async function enviar(e: React.FormEvent) {
    e.preventDefault();
    setErro(null);
    if (!form.clienteId || !form.acomodacaoId) {
      setErro("Selecione o cliente e a acomodação.");
      return;
    }
    setEnviando(true);
    try {
      await api.hospedagens.registrar({
        clienteId: Number(form.clienteId),
        acomodacaoId: Number(form.acomodacaoId),
        dataEntrada: form.dataEntrada || undefined,
      });
      router.push("/hospedagens");
    } catch (err) {
      setErro((err as Error).message);
      setEnviando(false);
    }
  }

  return (
    <>
      <div className="migalha">
        <Link href="/hospedagens">Hospedagens</Link> / nova
      </div>

      <PageHeader
        titulo="Registrar hospedagem"
        descricao="Vincule um cliente a um tipo de acomodação (check-in)."
      />

      {erro ? <div className="alerta falha">{erro}</div> : null}

      <div className="painel">
        <form className="form" onSubmit={enviar}>
          <div className="campo">
            <label>Cliente *</label>
            <select
              value={form.clienteId || ""}
              onChange={(e) => setForm({ ...form, clienteId: Number(e.target.value) })}
              required
            >
              <option value="" disabled>
                Selecione…
              </option>
              {clientes.map((c) => (
                <option key={c.id} value={c.id}>
                  {c.nome}
                  {c.titular ? "" : " (dependente)"}
                </option>
              ))}
            </select>
          </div>
          <div className="campo">
            <label>Acomodação *</label>
            <select
              value={form.acomodacaoId || ""}
              onChange={(e) => setForm({ ...form, acomodacaoId: Number(e.target.value) })}
              required
            >
              <option value="" disabled>
                Selecione…
              </option>
              {acomodacoes.map((a) => (
                <option key={a.id} value={a.id}>
                  {a.descricao}
                </option>
              ))}
            </select>
          </div>
          <div className="campo">
            <label>Data de entrada</label>
            <input
              type="date"
              value={form.dataEntrada}
              onChange={(e) => setForm({ ...form, dataEntrada: e.target.value })}
            />
            <small style={{ color: "#69788a" }}>Em branco usa a data de hoje.</small>
          </div>
          <div className="acoes campo largo">
            <button className="btn" type="submit" disabled={enviando}>
              {enviando ? "Registrando…" : "Registrar"}
            </button>
            <Link className="btn fantasma" href="/hospedagens">
              Cancelar
            </Link>
          </div>
        </form>
      </div>
    </>
  );
}
