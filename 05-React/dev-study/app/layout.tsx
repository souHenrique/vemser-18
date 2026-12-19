import type { Metadata } from "next";
import type { ReactNode } from "react";

import AccessibilityControls from "@/components/AccessibilityControls";
import Header from "@/components/Header";
import Footer from "@/components/Footer";
import SkipLink from "@/components/SkipLink";

import "./globals.css";

export const metadata: Metadata = {
  title: {
    default: "DevStudy",
    template: "%s | DevStudy"
  },
  description:
    "Mini site educacional sobre TypeScript, React e Next.js."
};

interface RootLayoutProps {
  children: ReactNode;
}

export default function RootLayout({ children }: RootLayoutProps) {
  return (
    <html lang="pt-BR">
      <body
        className="
          flex min-h-dvh flex-col
          bg-background text-foreground
        "
      >
        <SkipLink />

        <Header />

        <main
          id="conteudo-principal"
          tabIndex={-1}
          className="
            mx-auto w-full min-w-0
            max-w-6xl flex-1
            px-4 py-8
            sm:px-6 sm:py-10
            lg:px-8 lg:py-12
          "
        >
          {children}
        </main>

        <Footer />
        <AccessibilityControls />
      </body>
    </html>
  );
}
