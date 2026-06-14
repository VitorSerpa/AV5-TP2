import type { Metadata } from "next";
import type { ReactNode } from "react";

import Navbar from "@/components/Navbar";
import "./globals.css";

export const metadata: Metadata = {
  title: "Atlantis · Gestão de hospedagem",
  description: "Sistema Atlantis — aplicação web (AV5 / ATVV)",
};

export default function RootLayout({ children }: { children: ReactNode }) {
  return (
    <html lang="pt-br">
      <body>
        <Navbar />
        <main className="conteudo">{children}</main>
      </body>
    </html>
  );
}
