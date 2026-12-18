export default function SkipLink() {
  return (
    <a
      href="#conteudo-principal"
      className="
        sr-only
        focus:not-sr-only
        focus:absolute
        focus:top-4
        focus:left-4
        focus:z-50
        focus:rounded-lg
        focus:bg-action
        focus:px-4
        focus:py-3
        focus:font-semibold
        focus:text-white
      "
    >
      Ir para o conteúdo principal
    </a>
  );
}