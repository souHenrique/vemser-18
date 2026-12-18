import type { Metadata } from "next";

import StudySection from "@/components/StudySection";
import CodeBlock from "@/components/CodeBlock";

export const metadata: Metadata = {
  title: "TypeScript",
  description:
    "Entenda a transpilação do TypeScript para JavaScript."
};

export default function TypeScriptPage() {
  return (
    <>
      <h1 className="mb-3 text-3xl font-bold sm:text-4xl">
        TypeScript
      </h1>

      <p className="mb-8 text-base text-muted sm:text-lg">
        Entenda como o TypeScript é transformado
        em JavaScript.
      </p>

      <StudySection
        id="sobre-typescript"
        title="O que é TypeScript?"
      >
        <p>
          TypeScript é uma linguagem desenvolvida pela
          Microsoft que estende o JavaScript adicionando
          tipagem estática e recursos que auxiliam
          no desenvolvimento.
        </p>

        <p>
          Sua utilização permite identificar determinados
          erros antes da execução da aplicação.
        </p>
      </StudySection>

      <StudySection
        id="transpilacao"
        title="O que é transpilação?"
      >
        <p>
          Transpilação é o processo de transformar
          código-fonte de uma linguagem em outra
          de nível semelhante.
        </p>

        <p>
          No TypeScript, esse processo transforma
          arquivos TS em JavaScript, removendo as
          anotações de tipos e realizando outras
          transformações quando necessárias.
        </p>
      </StudySection>

      <StudySection
        id="exemplo-transpilacao"
        title="Exemplo de transpilação"
      >
        <div className="grid grid-cols-1 gap-4 md:grid-cols-2">
          <CodeBlock
            title="TypeScript"
            code={`function somar(a: number, b: number): number {
    return a + b;
}`}
          />

          <CodeBlock
            title="JavaScript"
            code={`function somar(a, b) {
    return a + b;
}`}
          />
        </div>

        <p>
          Observe que os tipos foram removidos,
          mas a lógica da função permaneceu a mesma.
        </p>
      </StudySection>

      <StudySection
        id="compilador-typescript"
        title="Como realizar a transpilação?"
      >
        <p>
          Podemos utilizar o compilador TypeScript
          para transformar um arquivo TS em JavaScript.
        </p>

        <CodeBlock
          title="Instalação do TypeScript"
          code="npm install -D typescript"
        />

        <CodeBlock
          title="Comando de transpilação"
          code="npx tsc exemplo.ts --target ES2020"
        />

        <p>
          O comando gera um arquivo JavaScript
          a partir do arquivo TypeScript.
        </p>
      </StudySection>

      <StudySection
        id="verificacao-tipos"
        title="Transpilação e verificação de tipos"
      >
        <p>
          A transpilação transforma o código TypeScript
          em JavaScript. A verificação de tipos analisa
          se os valores utilizados são compatíveis
          com os tipos declarados.
        </p>

        <p>
          Ferramentas como Vite e Next.js automatizam
          a transformação do código durante
          o desenvolvimento.
        </p>

        <CodeBlock
          title="Verificação de tipos sem gerar arquivos"
          code="npx tsc --noEmit"
        />
      </StudySection>

      <StudySection
        id="referencias-typescript"
        title="Referências"
      >
        <ul className="list-disc space-y-3 pl-5">
          <li>
            <a
              href="https://www.typescriptlang.org/docs/"
              className="
                inline-flex min-h-11 items-center
                text-primary underline
                underline-offset-4 hover:text-white
              "
            >
              Documentação oficial do TypeScript
            </a>
          </li>
        </ul>
      </StudySection>
    </>
  );
}