"use client";

import { useEffect, useState } from "react";
import { useRouter } from "next/navigation";
import Link from "next/link";

import { api } from "@/lib/api";
import type { ClienteDetalhe, DocumentoInput, TelefoneInput, TipoDocumento } from "@/lib/types";
import { dataBR, dataHoraBR } from "@/lib/format";
import { Badge, Carregando } from "@/components/ui";

const TIPOS: { valor: TipoDocumento; rotulo: string }[] = [
  { valor: "CPF", rotulo: "CPF" },
  { valor: "RG", rotulo: "RG" },
  { valor: "PASSAPORTE", rotulo: "Passaporte" },
];

export default function DetalheCliente({ params }: { params: { id: string } }) {
  const id = Number(params.id);
  const router = useRouter();

  const [cliente, setCliente] = useState<ClienteDetalhe | null>(null);
  const [erro, setErro] = useState<string | null>(null);

  const [doc, setDoc] = useState<DocumentoInput>({ numero: "", tipo: "CPF", dataExpedicao: "" });
  const [tel, setTel] = useState<TelefoneInput>({ ddd: "", numero: "" });

  const carregar = () =>
    api.clientes.buscar(id).then(setCliente).catch((e) => setErro(e.message));

  useEffect(() => {
    carregar();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [id]);

  async function adicionarDocumento(e: React.FormEvent) {
    e.preventDefault();
    try {
      const atualizado = await api.clientes.adicionarDocumento(id, doc);
      setCliente(atualizado);
      setDoc({ numero: "", tipo: "CPF", dataExpedicao: "" });
    } catch (err) {
      setErro((err as Error).message);
    }
  }

  async function adicionarTelefone(e: React.FormEvent) {
    e.preventDefault();
    try {
      const atualizado = await api.clientes.adicionarTelefone(id, tel);
      setCliente(atualizado);
      setTel({ ddd: "", numero: "" });
    } catch (err) {
      setErro((err as Error).message);
    }
  }

  async function remover() {
    if (!confirm("Remover este cliente?")) return;
    try {
      await api.clientes.remover(id);
      router.push("/clientes");
    } catch (err) {
      setErro((err as Error).message);
    }
  }

  if (erro && !cliente) return <div className="alerta falha">{erro}</div>;
  if (!cliente) return <Carregando />;

  return (
    <>
      <div className="migalha">
        <Link href="/clientes">Clientes</Link> / {cliente.nome}
      </div>

      <header className="cabecalho">
        <div>
          <h1>{cliente.nome}</h1>
          <p>
            {cliente.titular ? (
              <Badge cor="azul">Titular</Badge>
            ) : (
              <>
                Dependente de{" "}
                <Link className="linha-link" href={`/clientes/${cliente.titularDe?.id}`}>
                  {cliente.titularDe?.nome}
                </Link>
              </>
            )}
          </p>
        </div>
        <button className="btn perigo pequeno" onClick={remover}>
          Remover
        </button>
      </header>

      {erro ? <div className="alerta falha">{erro}</div> : null}

      <div className="painel">
        <h2>Dados</h2>
        <table className="tabela">
          <tbody>
            <tr>
              <td style={{ width: 220, color: "#69788a" }}>Nome social</td>
              <td>{cliente.nomeSocial || "—"}</td>
            </tr>
            <tr>
              <td style={{ color: "#69788a" }}>Data de nascimento</td>
              <td>{dataBR(cliente.dataNascimento)}</td>
            </tr>
            <tr>
              <td style={{ color: "#69788a" }}>Cadastrado em</td>
              <td>{dataHoraBR(cliente.dataCadastro)}</td>
            </tr>
          </tbody>
        </table>
      </div>

      {cliente.endereco ? (
        <div className="painel">
          <h2>Endereço</h2>
          <p className="endereco-linha">
            {cliente.endereco.rua}
            {cliente.endereco.bairro ? `, ${cliente.endereco.bairro}` : ""}
          </p>
          <p className="endereco-linha">
            {cliente.endereco.cidade} - {cliente.endereco.estado}, {cliente.endereco.pais}
          </p>
          <p className="endereco-linha">CEP: {cliente.endereco.codigoPostal}</p>
        </div>
      ) : null}

      <div className="painel">
        <h2>Telefones</h2>
        {cliente.telefones.length === 0 ? (
          <p className="vazio">Nenhum telefone.</p>
        ) : (
          <div className="chips" style={{ marginBottom: 16 }}>
            {cliente.telefones.map((t) => (
              <span className="chip" key={t.id}>
                ({t.ddd}) {t.numero}
              </span>
            ))}
          </div>
        )}
        <form className="form" onSubmit={adicionarTelefone}>
          <div className="campo">
            <label>DDD</label>
            <input value={tel.ddd} onChange={(e) => setTel({ ...tel, ddd: e.target.value })} required />
          </div>
          <div className="campo">
            <label>Número</label>
            <input value={tel.numero} onChange={(e) => setTel({ ...tel, numero: e.target.value })} required />
          </div>
          <div className="acoes campo largo">
            <button className="btn pequeno" type="submit">
              Adicionar telefone
            </button>
          </div>
        </form>
      </div>

      <div className="painel">
        <h2>Documentos</h2>
        {cliente.documentos.length === 0 ? (
          <p className="vazio">Nenhum documento.</p>
        ) : (
          <table className="tabela" style={{ marginBottom: 16 }}>
            <thead>
              <tr>
                <th>Tipo</th>
                <th>Número</th>
                <th>Expedição</th>
              </tr>
            </thead>
            <tbody>
              {cliente.documentos.map((d) => (
                <tr key={d.id}>
                  <td>{d.tipoDescricao}</td>
                  <td>{d.numero}</td>
                  <td>{dataBR(d.dataExpedicao)}</td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
        <form className="form" onSubmit={adicionarDocumento}>
          <div className="campo">
            <label>Tipo</label>
            <select value={doc.tipo} onChange={(e) => setDoc({ ...doc, tipo: e.target.value as TipoDocumento })}>
              {TIPOS.map((t) => (
                <option key={t.valor} value={t.valor}>
                  {t.rotulo}
                </option>
              ))}
            </select>
          </div>
          <div className="campo">
            <label>Número</label>
            <input value={doc.numero} onChange={(e) => setDoc({ ...doc, numero: e.target.value })} required />
          </div>
          <div className="campo">
            <label>Data de expedição</label>
            <input
              type="date"
              value={doc.dataExpedicao}
              onChange={(e) => setDoc({ ...doc, dataExpedicao: e.target.value })}
            />
          </div>
          <div className="acoes campo largo">
            <button className="btn pequeno" type="submit">
              Adicionar documento
            </button>
          </div>
        </form>
      </div>

      {cliente.titular ? (
        <div className="painel">
          <div className="painel-cabecalho">
            <h2>Dependentes</h2>
            <Link className="btn fantasma pequeno" href={`/clientes/${cliente.id}/dependentes/novo`}>
              + Novo dependente
            </Link>
          </div>
          {cliente.dependentes.length === 0 ? (
            <p className="vazio">Nenhum dependente.</p>
          ) : (
            <table className="tabela">
              <thead>
                <tr>
                  <th>Nome</th>
                  <th>Nascimento</th>
                </tr>
              </thead>
              <tbody>
                {cliente.dependentes.map((d) => (
                  <tr key={d.id}>
                    <td>
                      <Link className="linha-link" href={`/clientes/${d.id}`}>
                        {d.nome}
                      </Link>
                    </td>
                    <td>{dataBR(d.dataNascimento)}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          )}
        </div>
      ) : null}
    </>
  );
}
