export default function Footer() {
  return (
    <footer
      className="
        border-t border-outline
        bg-background px-4 py-6
        text-center sm:px-6
        lg:px-8
      "
    >
      <div className="mx-auto max-w-6xl space-y-2">
        <p className="text-lg font-bold text-accent">
          DevStudy
        </p>

        <p className="text-sm text-muted">
          Projeto educacional de desenvolvimento web.
        </p>

        <p className="text-sm text-muted">
          Desenvolvido com React, TypeScript e Next.js.
        </p>
      </div>
    </footer>
  );
}