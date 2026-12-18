import type { ReactNode } from "react";

interface StudySectionProps {
    id: string;
    title: string;
    children: ReactNode;
}

export default function StudySection({
  id,
  title,
  children
}: StudySectionProps) {
  return (
    <section
      aria-labelledby={id}
      className="
        mb-6 min-w-0 rounded-xl
        border border-outline
        bg-surface p-4
        sm:p-6 lg:p-8
      "
    >
      <h2
        id={id}
        className="
          mb-4 text-xl font-bold
          text-accent sm:text-2xl
        "
      >
        {title}
      </h2>

      <div className="space-y-4 leading-relaxed text-muted">
        {children}
      </div>
    </section>
  );
}