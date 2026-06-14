"use client";

import Link from "next/link";
import { usePathname } from "next/navigation";

const itens = [
  { href: "/", rotulo: "Painel", exato: true },
  { href: "/clientes", rotulo: "Clientes" },
  { href: "/acomodacoes", rotulo: "Acomodações" },
  { href: "/hospedagens", rotulo: "Hospedagens" },
];

export default function Navbar() {
  const caminho = usePathname();

  const ativo = (href: string, exato?: boolean) =>
    exato ? caminho === href : caminho === href || caminho.startsWith(href + "/");

  return (
    <header className="topo">
      <div className="topo-inner">
        <Link href="/" className="marca">
          <span className="monograma">A</span>
          <div>
            <div className="nome">Atlantis</div>
            <div className="tag">Gestão de hospedagem</div>
          </div>
        </Link>

        <nav>
          {itens.map((it) => (
            <Link
              key={it.href}
              href={it.href}
              className={ativo(it.href, it.exato) ? "ativo" : ""}
            >
              {it.rotulo}
            </Link>
          ))}
        </nav>
      </div>
    </header>
  );
}
