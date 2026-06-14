"use client";

import { useEffect, useState } from "react";
import { useRouter } from "next/navigation";
import Link from "next/link";

import { api } from "@/lib/api";
import type { ClienteDetalhe, DependenteInput } from "@/lib/types";
import { PageHeader } from "@/components/ui";

export default function NovoDependente({ params }: { params: { id: string } }) {
  const titularId = Number(params.id);
  const router = useRouter();

  const [titular, setTitular] = useState<ClienteDetalhe | null>(null);
  const [form, setForm] = useState<DependenteInput>({ nome: "", nomeSocial: "", dataNascimento: "" });
  const [erro, setErro] = useState<string | null>(null);
  const [enviando, setEnviando] = useState(false);

  useEffect(() => {
    api.clientes.buscar(titularId).then(setTitular).catch((e) => setErro(e.message));
  }, [titularId]);

  async function enviar(e: React.FormEvent) {
    e.preventDefault();
    setErro(null);
    setEnviando(true);
    try {
      await api.clientes.criarDependente(titularId, form);
      router.push(`/clientes/${titularId}`);
    } catch (err) {
      setErro((err as Error).message);
      setEnviando(false);
    }
  }

  return (
    <>
      <div className="migalha">
        <Link href="/clientes">Clientes</Link> /{" "}
        <Link href={`/clientes/${titularId}`}>{titular?.nome ?? "titular"}</Link> / novo dependente
      </div>

      <PageHeader
        titulo="Novo dependente"
        descricao={titular ? `Vinculado a ${titular.nome}.` : undefined}
      />

      {erro ? <div className="alerta falha">{erro}</div> : null}

      <div className="painel">
        <form className="form" onSubmit={enviar}>
          <div className="campo">
            <label>Nome *</label>
            <input value={form.nome} onChange={(e) => setForm({ ...form, nome: e.target.value })} required />
          </div>
          <div className="campo">
            <label>Nome social</label>
            <input
              value={form.nomeSocial}
              onChange={(e) => setForm({ ...form, nomeSocial: e.target.value })}
            />
          </div>
          <div className="campo">
            <label>Data de nascimento</label>
            <input
              type="date"
              value={form.dataNascimento}
              onChange={(e) => setForm({ ...form, dataNascimento: e.target.value })}
            />
          </div>
          <div className="acoes campo largo">
            <button className="btn" type="submit" disabled={enviando}>
              {enviando ? "Salvando…" : "Cadastrar dependente"}
            </button>
            <Link className="btn fantasma" href={`/clientes/${titularId}`}>
              Cancelar
            </Link>
          </div>
        </form>
      </div>
    </>
  );
}
