# DevStudy

Mini site educacional do Vem Ser DBC sobre TypeScript, React e Next.js. As páginas reúnem explicações em português, exemplos de código e referências para aprofundar cada tema.

## Conteúdo

| Rota | O que você encontra |
| --- | --- |
| `/` | Página inicial com os cards de estudo |
| `/typescript` | Transpilação de TypeScript para JavaScript, com exemplos e comandos |
| `/react` | Estrutura de um projeto React com Vite, React DOM e roteamento com React Router |
| `/nextjs` | App Router, Pages Router, Server Components e Client Components, com um contador interativo |

## Como rodar localmente

Com Node.js 22.13 ou mais recente e npm instalados, execute na raiz do repositório:

```bash
cd 05-React/dev-study
npm ci
npm run dev
```

Abra o [DevStudy no navegador](http://localhost:3000).

| Comando | Uso |
| --- | --- |
| `npm run dev` | Inicia o servidor de desenvolvimento |
| `npm run lint` | Verifica o código com ESLint |
| `npm run build` | Gera o build de produção |
| `npm start` | Executa o build de produção após `npm run build` |

## Aparência e acessibilidade

- O botão de sol e lua no cabeçalho alterna entre os modos claro e escuro.
- O botão flutuante de acessibilidade abre os controles **A−**, **A+** e **Alto contraste**. A escala de fonte vai de 75% a 200%.
- O link **Ir para o conteúdo principal** aparece ao receber foco pelo teclado.
- As preferências de tema, fonte e contraste são salvas no navegador.

## Estrutura do projeto

- `app/` contém as quatro rotas do App Router, o layout compartilhado e os estilos globais.
- `components/` reúne o cabeçalho, o rodapé, os cards, os blocos de código e os controles interativos.
- `data/topics.ts` reúne os dados usados pelos cards da página inicial.

O projeto usa Next.js, React, TypeScript, Tailwind CSS e React Icons.
