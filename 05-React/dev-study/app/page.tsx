import Image from "next/image";
import Header from "@/components/Header";
import Footer from "@/components/Footer";
import TopicCard from "@/components/TopicCard";
import StudySection from "@/components/StudySection";
import CodeBlock from "@/components/CodeBlock";
import Counter from "@/components/Counter";

export default function Home() {
  return (
    <div className="flex flex-col flex-1 items-center justify-center bg-zinc-50 font-sans dark:bg-black">
      <Header></Header>
      <TopicCard
        title="TypeScript"
        description="Aprenda sobre transpilação."
        href="/typescript"
        abbreviation="TS"
      />
      <StudySection
        id="sobre-react"
        title="O que é React?"
      >
        <p>
          React é uma biblioteca JavaScript utilizada
          para construir interfaces.
        </p>
      </StudySection>
      <CodeBlock
          title="Exemplo em JavaScript"
          code={`function somar(a, b) {
          return a + b;
        }`}
      />
      <main className="flex flex-1 w-full max-w-3xl flex-col items-center justify-between py-32 px-16 bg-white dark:bg-black sm:items-start">
        teste
      </main>
      <Footer></Footer>
    </div>
  );
}
