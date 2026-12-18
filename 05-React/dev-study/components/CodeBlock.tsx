interface CodeBlockProps {
    title: string;
    code: string;
}

export default function CodeBlock({ title, code }: CodeBlockProps) {
    return (
    <div className="min-w-0 space-y-2">
      <h3 className="font-semibold text-primary">
        {title}
      </h3>
    <pre
        className="
          whitespace-pre-wrap
          wrap-anywhere
          rounded-lg border border-outline
          bg-background p-3
          text-sm leading-relaxed
          text-foreground sm:p-4
        "
      >
        <code>{code}</code>
      </pre>
    </div>
  );
}