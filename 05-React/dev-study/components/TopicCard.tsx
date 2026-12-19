import Link from "next/link";
import type { IconType } from "react-icons";
import { SiNextdotjs, SiReact, SiTypescript } from "react-icons/si";

const topicIcons: Partial<Record<string, IconType>> = {
  "/typescript": SiTypescript,
  "/react": SiReact,
  "/nextjs": SiNextdotjs,
};

interface TopicCardProps {
    title: string;
    description: string;
    href: string;
    abbreviation: string;
}

export default function TopicCard({
  title,
  description,
  href,
  abbreviation
}: TopicCardProps) {
  const Icon = topicIcons[href];
  return (
    <article
      className="
        flex h-full min-w-0 flex-col
        rounded-xl border border-outline
        bg-surface p-5
        sm:p-6
      "
    >
      <span
        aria-hidden="true"
        className="mb-4 grid size-12 place-items-center rounded-lg border border-outline bg-background text-primary"
      >
        {Icon ? <Icon className="size-7" /> : abbreviation}
      </span>

      <h3 className="mb-3 text-xl font-bold sm:text-2xl">
        {title}
      </h3>

      <p className="mb-5 flex-1 text-muted">
        {description}
      </p>

      <Link
        href={href}
        className="
          inline-flex min-h-11 w-fit
          items-center gap-2 rounded-md
          font-semibold text-primary
          underline underline-offset-4
          hover:text-white
        "
      >
        Estudar {title}

        <span aria-hidden="true">
          →
        </span>
      </Link>
    </article>
  );
}