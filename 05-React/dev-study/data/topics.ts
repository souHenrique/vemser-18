interface Topic {
    title: string;
    description: string;
    href: string;
    abbreviation: string;
}

export const topics: Topic[] = [
  {
    title: "TypeScript",
    description:
      "Entenda a tipagem estática e o processo de transpilação para JavaScript.",
    href: "/typescript",
    abbreviation: "TS"
  },
  {
    title: "React",
    description:
      "Conheça a estrutura do React com Vite, React DOM e React Router.",
    href: "/react",
    abbreviation: "R"
  },
  {
    title: "Next.js",
    description:
      "Explore App Router, Pages Router, Server Components e Client Components.",
    href: "/nextjs",
    abbreviation: "N"
  }
];