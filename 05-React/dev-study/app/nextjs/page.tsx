import type { Metadata } from "next";

import StudySection from "@/components/StudySection";
import CodeBlock from "@/components/CodeBlock";
import Counter from "@/components/Counter";

export const metadata: Metadata = {
  title: "Next.js",
  description:
    "Aprenda App Router, Pages Router, Server Components e Client Components."
};

export default function NextPage() {
  return (
    <>
      <h1 className="mb-3 text-3xl font-bold sm:text-4xl">
        Next.js
      </h1>

      <p className="mb-8 text-base text-muted sm:text-lg">
        Explore a arquitetura e os recursos
        do framework Next.js.
      </p>

      <StudySection
        id="sobre-nextjs"
        title="O que é Next.js?"
      >
        <p>
          Next.js é um framework baseado em React,
          desenvolvido pela Vercel, que oferece recursos
          integrados de roteamento, renderização
          e desenvolvimento web.
        </p>
      </StudySection>

      <StudySection
        id="app-router"
        title="App Router"
      >
        <p>
          App Router é o sistema moderno de roteamento
          do Next.js. Ele utiliza o diretório app
          para definir as rotas da aplicação.
        </p>

        <CodeBlock
          title="Estrutura do App Router"
          code={`app/
├── layout.tsx
├── page.tsx
├── typescript/
│   └── page.tsx
├── react/
│   └── page.tsx
└── nextjs/
    └── page.tsx`}
        />

        <p>
          Este mini site utiliza App Router para
          organizar todas as suas páginas.
        </p>

        <p>
          O arquivo layout.tsx define a estrutura
          compartilhada, enquanto page.tsx representa
          o conteúdo de uma rota.
        </p>
      </StudySection>

      <StudySection
        id="pages-router"
        title="Pages Router"
      >
        <p>
          Pages Router é o sistema original de
          roteamento do Next.js. Ele utiliza o
          diretório pages para definir as rotas.
        </p>

        <CodeBlock
          title="Estrutura do Pages Router"
          code={`pages/
├── index.tsx
├── typescript.tsx
├── react.tsx
├── nextjs.tsx
└── _app.tsx`}
        />

        <p>
          Diferentemente do App Router, o Pages Router
          não oferece suporte aos React Server Components.
        </p>
      </StudySection>

      <StudySection
        id="server-components"
        title="Server Components"
      >
        <p>
          Server Components são componentes processados
          no ambiente do servidor ou durante a build.
        </p>

        <p>
          Eles permitem buscar dados e acessar recursos
          privados sem enviar o código específico
          do servidor ao navegador.
        </p>

        <CodeBlock
          title="Exemplo de Server Component"
          code={`export default function SobrePage() {
  return (
    <h1>Server Component</h1>
  );
}`}
        />

        <p>
          Esta página é um exemplo de Server Component,
          pois não possui a diretiva use client.
        </p>
      </StudySection>

      <StudySection
        id="client-components"
        title="Client Components"
      >
        <p>
          Client Components são utilizados quando
          precisamos de interatividade, estados,
          eventos ou APIs do navegador.
        </p>

        <p>
          A diretiva use client estabelece uma fronteira
          entre os módulos do servidor e do cliente.
        </p>

        <CodeBlock
          title="Exemplo de Client Component"
          code={`"use client";

import { useState } from "react";

export default function Contador() {
  const [count, setCount] = useState(0);

  return (
    <button
      type="button"
      onClick={() => setCount(count + 1)}
    >
      Contador: {count}
    </button>
  );
}`}
        />

        <Counter initialValue={0} />

        <p className="text-sm text-muted">
          O contador acima é um Client Component
          inserido dentro de um Server Component.
          Seu valor inicial é recebido por props.
        </p>

        <p>
          Client Components também podem participar
          da geração inicial de HTML no servidor.
          A interatividade é disponibilizada no
          navegador por meio da hidratação.
        </p>
      </StudySection>

      <StudySection
        id="referencias-nextjs"
        title="Referências"
      >
        <ul className="list-disc space-y-3 pl-5">
          <li>
            <a
              href="https://nextjs.org/docs/app"
              className="
                inline-flex min-h-11 items-center
                text-primary underline
                underline-offset-4 hover:text-white
              "
            >
              Documentação do App Router
            </a>
          </li>

          <li>
            <a
              href="https://nextjs.org/docs/pages"
              className="
                inline-flex min-h-11 items-center
                text-primary underline
                underline-offset-4 hover:text-white
              "
            >
              Documentação do Pages Router
            </a>
          </li>

          <li>
            <a
              href="https://nextjs.org/docs/app/getting-started/server-and-client-components"
              className="
                inline-flex min-h-11 items-center
                text-primary underline
                underline-offset-4 hover:text-white
              "
            >
              Documentação de Server e Client Components
            </a>
          </li>
        </ul>
      </StudySection>
    </>
  );
}