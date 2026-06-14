import type { ReactNode } from "react";

export function PageHeader({
  titulo,
  descricao,
  acao,
}: {
  titulo: string;
  descricao?: string;
  acao?: ReactNode;
}) {
  return (
    <header className="cabecalho">
      <div>
        <h1>{titulo}</h1>
        {descricao ? <p>{descricao}</p> : null}
      </div>
      {acao}
    </header>
  );
}

export function Carregando({ texto = "Carregando…" }: { texto?: string }) {
  return <div className="carregando">{texto}</div>;
}

export function Vazio({ texto }: { texto: string }) {
  return <div className="vazio">{texto}</div>;
}

export function Alerta({
  tipo,
  children,
}: {
  tipo: "sucesso" | "falha";
  children: ReactNode;
}) {
  return <div className={`alerta ${tipo}`}>{children}</div>;
}

export function Badge({
  cor,
  children,
}: {
  cor: "verde" | "cinza" | "azul" | "ambar";
  children: ReactNode;
}) {
  return <span className={`badge ${cor}`}>{children}</span>;
}
