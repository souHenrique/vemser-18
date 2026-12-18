import type { Metadata } from "next";

import StudySection from "@/components/StudySection";
import CodeBlock from "@/components/CodeBlock";

export const metadata: Metadata = {
  title: "React",
  description:
    "Conheça React com Vite, React DOM e React Router."
};

export default function ReactPage() {
  return (
    <>
      <h1 className="mb-3 text-3xl font-bold sm:text-4xl">
        React
      </h1>

      <p className="mb-8 text-base text-muted sm:text-lg">
        Conheça o React com Vite, React DOM
        e React Router.
      </p>

      <StudySection
        id="react-vite"
        title="React com Vite"
      >
        <p>
          React é uma biblioteca JavaScript criada
          originalmente pelo Facebook, atualmente Meta,
          utilizada para construir interfaces baseadas
          em componentes.
        </p>

        <p>
          Vite é uma ferramenta que fornece um servidor
          de desenvolvimento e recursos de build
          para aplicações web modernas.
        </p>

        <CodeBlock
          title="Criação de um projeto React com Vite"
          code="npm create vite@latest react-estudo -- --template react-ts"
        />

        <CodeBlock
          title="Estrutura de pastas"
          code={`projeto-react/
├── public/
├── src/
│   ├── components/
│   ├── pages/
│   ├── App.tsx
│   ├── main.tsx
│   └── index.css
├── index.html
├── package.json
├── tsconfig.json
└── vite.config.ts`}
        />

        <p>
          O arquivo main.tsx é responsável por inicializar
          a aplicação React, enquanto App.tsx representa
          seu componente principal.
        </p>
      </StudySection>

      <StudySection
        id="react-dom"
        title="React DOM"
      >
        <p>
          DOM significa Document Object Model e representa
          a estrutura de um documento HTML como uma
          árvore de objetos.
        </p>

        <p>
          React DOM é o pacote responsável pela integração
          dos componentes React com o DOM do navegador.
        </p>

        <p>
          A função createRoot cria uma raiz React
          associada a um elemento HTML.
        </p>

        <CodeBlock
          title="Exemplo de inicialização do React"
          code={`import { createRoot } from "react-dom/client";
import App from "./App";

createRoot(
  document.getElementById("root")!
).render(<App />);`}
        />

        <p>
          Quando o estado de um componente é alterado,
          o React calcula as mudanças necessárias e
          aplica as atualizações correspondentes ao DOM.
        </p>
      </StudySection>

      <StudySection
        id="react-router"
        title="React Router"
      >
        <p>
          React Router é uma biblioteca que permite
          associar URLs a componentes e realizar a
          navegação entre páginas de uma aplicação React.
        </p>

        <dl className="space-y-4">
          <div>
            <dt className="font-bold text-foreground">
              Criadores originais
            </dt>

            <dd>
              Michael Jackson e Ryan Florence.
            </dd>
          </div>

          <div>
            <dt className="font-bold text-foreground">
              Projeto responsável
            </dt>

            <dd>
              Projeto de código aberto React Router,
              historicamente associado à equipe Remix.
            </dd>
          </div>

          <div>
            <dt className="font-bold text-foreground">
              Versão estável
            </dt>

            <dd>
              A versão publicada pode ser consultada
              diretamente no registro npm.
            </dd>
          </div>

          <div>
            <dt className="font-bold text-foreground">
              Aplicação
            </dt>

            <dd>
              Navegação, rotas dinâmicas, rotas aninhadas
              e gerenciamento de URLs.
            </dd>
          </div>

          <div>
            <dt className="font-bold text-foreground">
              Licença
            </dt>

            <dd>MIT.</dd>
          </div>
        </dl>

        <CodeBlock
          title="Consulta da versão atual"
          code="npm view react-router version"
        />

        <CodeBlock
          title="Instalação do React Router"
          code="npm install react-router"
        />
      </StudySection>

      <StudySection
        id="exemplo-react-router"
        title="Exemplo de roteamento"
      >
        <CodeBlock
          title="Roteamento declarativo"
          code={`import {
  BrowserRouter,
  Routes,
  Route,
  Link
} from "react-router";

function App() {
  return (
    <BrowserRouter>
      <nav aria-label="Navegação principal">
        <Link to="/">Início</Link>
        <Link to="/sobre">Sobre</Link>
      </nav>

      <Routes>
        <Route
          path="/"
          element={<h1>Início</h1>}
        />

        <Route
          path="/sobre"
          element={<h1>Sobre</h1>}
        />
      </Routes>
    </BrowserRouter>
  );
}`}
        />

        <p>
          Neste mini site não utilizamos React Router,
          pois o Next.js possui seu próprio sistema
          de roteamento.
        </p>
      </StudySection>

      <StudySection
        id="referencias-react"
        title="Referências"
      >
        <ul className="list-disc space-y-3 pl-5">
          <li>
            <a
              href="https://react.dev/"
              className="
                inline-flex min-h-11 items-center
                text-primary underline
                underline-offset-4 hover:text-white
              "
            >
              Documentação oficial do React
            </a>
          </li>

          <li>
            <a
              href="https://vite.dev/"
              className="
                inline-flex min-h-11 items-center
                text-primary underline
                underline-offset-4 hover:text-white
              "
            >
              Documentação oficial do Vite
            </a>
          </li>

          <li>
            <a
              href="https://reactrouter.com/"
              className="
                inline-flex min-h-11 items-center
                text-primary underline
                underline-offset-4 hover:text-white
              "
            >
              Documentação oficial do React Router
            </a>
          </li>
        </ul>
      </StudySection>
    </>
  );
}