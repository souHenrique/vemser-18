import Link from "next/link";
import NavLink from "@/components/NavLink";
import ThemeSelector from "@/components/ThemeSelector";

export default function Header() {
    return (
    <header className="border-b border-outline bg-background">
      <div
        className="
          mx-auto flex max-w-6xl
          flex-wrap items-center justify-center gap-3
          px-4 py-4
          sm:px-6
          lg:grid lg:grid-cols-[minmax(0,1fr)_auto_minmax(0,1fr)]
          lg:px-8 lg:[&>nav+*]:justify-self-end
        "
      >
        <Link
          href="/"
          className="
            inline-flex min-h-11 items-center lg:justify-self-start
            rounded-md text-2xl font-bold
            text-accent hover:underline
          "
        >
          DevStudy
        </Link>

        <nav aria-label="Navegação principal">
          <ul
            className="
              flex flex-wrap items-center justify-center
              gap-1 sm:gap-2
            "
          >
            <li>
              <NavLink href="/">Início</NavLink>
            </li>

            <li>
              <NavLink href="/typescript">
                TypeScript
              </NavLink>
            </li>

            <li>
              <NavLink href="/react">
                React
              </NavLink>
            </li>

            <li>
              <NavLink href="/nextjs">
                Next.js
              </NavLink>
            </li>
          </ul>
        </nav>
        
        <ThemeSelector />
      </div>
    </header>
  );
}
