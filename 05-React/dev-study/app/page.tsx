import Link from "next/link";

import TopicCard from "@/components/TopicCard";
import { topics } from "@/data/topics";

export default function HomePage() {
  return (
    <>
      <section
        aria-labelledby="hero-title"
        className="
          py-8 text-center
          sm:py-12 lg:py-20
        "
      >
        <p
          className="
            text-sm font-semibold
            uppercase tracking-widest
            text-primary
          "
        >
          Desenvolvimento web moderno
        </p>

        <h1
          id="hero-title"
          className="
            mx-auto mt-5 max-w-3xl
            text-3xl font-bold leading-tight
            sm:text-4xl md:text-5xl
            lg:text-6xl
          "
        >
          Aprenda. Desenvolva.

          <span className="block text-accent">
            Evolua.
          </span>
        </h1>

        <p
          className="
            mx-auto mt-5 max-w-2xl
            text-base leading-relaxed
            text-muted sm:text-lg
          "
        >
          Explore os fundamentos do TypeScript,
          React e Next.js em um único lugar.
        </p>

        <Link
          href="/typescript"
          className="
            mt-6 inline-flex min-h-11
            items-center justify-center
            rounded-lg bg-action
            px-6 py-3 font-semibold
            text-white hover:bg-action-hover
          "
        >
          Começar a estudar
        </Link>
      </section>

      <section aria-labelledby="topics-title">
        <h2
          id="topics-title"
          className="
            mb-6 text-2xl font-bold
            sm:text-3xl
          "
        >
          Conteúdos de estudo
        </h2>

        <div
          className="
            grid grid-cols-1 gap-4
            sm:grid-cols-2 sm:gap-6
            lg:grid-cols-3
          "
        >
          {topics.map((topic) => (
            <TopicCard
              key={topic.href}
              title={topic.title}
              description={topic.description}
              href={topic.href}
              abbreviation={topic.abbreviation}
            />
          ))}
        </div>
      </section>
    </>
  );
}
