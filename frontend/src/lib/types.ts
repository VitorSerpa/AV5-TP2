// Tipos espelhando os DTOs expostos pela API REST do backend Atlantis.

export type NomeAcomodacao =
  | "SOLTEIRO_SIMPLES"
  | "SOLTEIRO_MAIS"
  | "CASAL_SIMPLES"
  | "FAMILIA_SIMPLES"
  | "FAMILIA_MAIS"
  | "FAMILIA_SUPER";

export type TipoDocumento = "CPF" | "RG" | "PASSAPORTE";

export interface Acomodacao {
  id: number;
  nome: NomeAcomodacao;
  descricao: string;
  camaSolteiro: number;
  camaCasal: number;
  suite: number;
  climatizacao: boolean;
  garagem: number;
}

export interface Telefone {
  id: number;
  ddd: string;
  numero: string;
}

export interface Endereco {
  id: number;
  rua: string;
  bairro: string;
  cidade: string;
  estado: string;
  pais: string;
  codigoPostal: string;
}

export interface Documento {
  id: number;
  numero: string;
  tipo: TipoDocumento;
  tipoDescricao: string;
  dataExpedicao: string | null;
}

export interface ClienteResumo {
  id: number;
  nome: string;
  nomeSocial: string | null;
  dataNascimento: string | null;
  titular: boolean;
  quantidadeDependentes: number;
}

export interface ClienteDetalhe {
  id: number;
  nome: string;
  nomeSocial: string | null;
  dataNascimento: string | null;
  dataCadastro: string;
  titular: boolean;
  titularDe: ClienteResumo | null;
  endereco: Endereco | null;
  telefones: Telefone[];
  documentos: Documento[];
  dependentes: ClienteResumo[];
}

export interface Hospedagem {
  id: number;
  clienteId: number;
  clienteNome: string;
  acomodacaoId: number;
  acomodacaoNome: NomeAcomodacao;
  acomodacaoDescricao: string;
  dataEntrada: string;
  dataSaida: string | null;
  ativa: boolean;
}

export interface Dashboard {
  totalTitulares: number;
  totalClientes: number;
  totalAcomodacoes: number;
  hospedesAcomodados: number;
  hospedagensAtivas: Hospedagem[];
}

// ----- payloads de entrada -----

export interface TitularInput {
  nome: string;
  nomeSocial?: string;
  dataNascimento?: string;
  rua?: string;
  bairro?: string;
  cidade?: string;
  estado?: string;
  pais?: string;
  codigoPostal?: string;
  telefoneDdd?: string;
  telefoneNumero?: string;
}

export interface DependenteInput {
  nome: string;
  nomeSocial?: string;
  dataNascimento?: string;
}

export interface DocumentoInput {
  numero: string;
  tipo: TipoDocumento;
  dataExpedicao?: string;
}

export interface TelefoneInput {
  ddd: string;
  numero: string;
}

export interface HospedagemInput {
  clienteId: number;
  acomodacaoId: number;
  dataEntrada?: string;
}
