import type {
  Acomodacao,
  ClienteDetalhe,
  ClienteResumo,
  Dashboard,
  DependenteInput,
  DocumentoInput,
  Hospedagem,
  HospedagemInput,
  TelefoneInput,
  TitularInput,
} from "./types";

const BASE = "/api";

/** Erro com mensagem amigavel vinda do backend ({ erro: "..." }). */
export class ApiError extends Error {
  status: number;
  constructor(message: string, status: number) {
    super(message);
    this.status = status;
  }
}

async function pedir<T>(caminho: string, init?: RequestInit): Promise<T> {
  const resposta = await fetch(BASE + caminho, {
    headers: { "Content-Type": "application/json" },
    cache: "no-store",
    ...init,
  });

  if (!resposta.ok) {
    const corpo = await resposta.json().catch(() => ({}));
    throw new ApiError(corpo?.erro ?? "Falha na requisicao", resposta.status);
  }

  // 204 No Content
  if (resposta.status === 204) {
    return undefined as T;
  }
  return resposta.json() as Promise<T>;
}

export const api = {
  dashboard: () => pedir<Dashboard>("/dashboard"),

  acomodacoes: {
    listar: () => pedir<Acomodacao[]>("/acomodacoes"),
  },

  clientes: {
    listarTitulares: () => pedir<ClienteResumo[]>("/clientes/titulares"),
    listarTodos: () => pedir<ClienteResumo[]>("/clientes"),
    buscar: (id: number) => pedir<ClienteDetalhe>(`/clientes/${id}`),
    criarTitular: (dados: TitularInput) =>
      pedir<ClienteDetalhe>("/clientes/titulares", {
        method: "POST",
        body: JSON.stringify(dados),
      }),
    criarDependente: (titularId: number, dados: DependenteInput) =>
      pedir<ClienteDetalhe>(`/clientes/${titularId}/dependentes`, {
        method: "POST",
        body: JSON.stringify(dados),
      }),
    adicionarDocumento: (clienteId: number, dados: DocumentoInput) =>
      pedir<ClienteDetalhe>(`/clientes/${clienteId}/documentos`, {
        method: "POST",
        body: JSON.stringify(dados),
      }),
    adicionarTelefone: (clienteId: number, dados: TelefoneInput) =>
      pedir<ClienteDetalhe>(`/clientes/${clienteId}/telefones`, {
        method: "POST",
        body: JSON.stringify(dados),
      }),
    remover: (id: number) =>
      pedir<void>(`/clientes/${id}`, { method: "DELETE" }),
  },

  hospedagens: {
    listar: () => pedir<Hospedagem[]>("/hospedagens"),
    listarAtivas: () => pedir<Hospedagem[]>("/hospedagens/ativas"),
    registrar: (dados: HospedagemInput) =>
      pedir<Hospedagem>("/hospedagens", {
        method: "POST",
        body: JSON.stringify(dados),
      }),
    encerrar: (id: number) =>
      pedir<void>(`/hospedagens/${id}/encerrar`, { method: "PATCH" }),
  },
};
