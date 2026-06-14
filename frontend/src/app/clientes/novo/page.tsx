"use client";

import { useState } from "react";
import { useRouter } from "next/navigation";
import Link from "next/link";

import { api } from "@/lib/api";
import type { TitularInput } from "@/lib/types";
import { PageHeader } from "@/components/ui";

const vazio: TitularInput = {
  nome: "",
  nomeSocial: "",
  dataNascimento: "",
  rua: "",
  bairro: "",
  cidade: "",
  estado: "",
  pais: "",
  codigoPostal: "",
  telefoneDdd: "",
  telefoneNumero: "",
};

export default function NovoTitular() {
  const router = useRouter();
  const [form, setForm] = useState<TitularInput>(vazio);
  const [erro, setErro] = useState<string | null>(null);
  const [enviando, setEnviando] = useState(false);

  const set = (campo: keyof TitularInput) => (e: React.ChangeEvent<HTMLInputElement>) =>
    setForm((f) => ({ ...f, [campo]: e.target.value }));

  async function enviar(e: React.FormEvent) {
    e.preventDefault();
    setErro(null);
    setEnviando(true);
    try {
      const criado = await api.clientes.criarTitular(form);
      router.push(`/clientes/${criado.id}`);
    } catch (err) {
      setErro((err as Error).message);
      setEnviando(false);
    }
  }

  return (
    <>
      <PageHeader
        titulo="Novo titular"
        descricao="Cadastre o cliente titular. Documentos e telefones extras podem ser adicionados depois."
      />

      {erro ? <div className="alerta falha">{erro}</div> : null}

      <div className="painel">
        <form className="form" onSubmit={enviar}>
          <fieldset className="bloco campo largo">
            <div className="titulo-bloco">Dados pessoais</div>
            <div className="form">
              <div className="campo">
                <label>Nome *</label>
                <input value={form.nome} onChange={set("nome")} required />
              </div>
              <div className="campo">
                <label>Nome social</label>
                <input value={form.nomeSocial} onChange={set("nomeSocial")} />
              </div>
              <div className="campo">
                <label>Data de nascimento</label>
                <input type="date" value={form.dataNascimento} onChange={set("dataNascimento")} />
              </div>
            </div>
          </fieldset>

          <fieldset className="bloco campo largo">
            <div className="titulo-bloco">Endereço</div>
            <div className="form">
              <div className="campo largo">
                <label>Rua</label>
                <input value={form.rua} onChange={set("rua")} />
              </div>
              <div className="campo">
                <label>Bairro</label>
                <input value={form.bairro} onChange={set("bairro")} />
              </div>
              <div className="campo">
                <label>Cidade</label>
                <input value={form.cidade} onChange={set("cidade")} />
              </div>
              <div className="campo">
                <label>Estado</label>
                <input value={form.estado} onChange={set("estado")} />
              </div>
              <div className="campo">
                <label>País</label>
                <input value={form.pais} onChange={set("pais")} />
              </div>
              <div className="campo">
                <label>Código postal</label>
                <input value={form.codigoPostal} onChange={set("codigoPostal")} />
              </div>
            </div>
          </fieldset>

          <fieldset className="bloco campo largo">
            <div className="titulo-bloco">Telefone (opcional)</div>
            <div className="form">
              <div className="campo">
                <label>DDD</label>
                <input value={form.telefoneDdd} onChange={set("telefoneDdd")} />
              </div>
              <div className="campo">
                <label>Número</label>
                <input value={form.telefoneNumero} onChange={set("telefoneNumero")} />
              </div>
            </div>
          </fieldset>

          <div className="acoes campo largo">
            <button className="btn" type="submit" disabled={enviando}>
              {enviando ? "Salvando…" : "Cadastrar"}
            </button>
            <Link className="btn fantasma" href="/clientes">
              Cancelar
            </Link>
          </div>
        </form>
      </div>
    </>
  );
}
