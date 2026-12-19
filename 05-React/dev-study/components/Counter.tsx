"use client";

import { useState } from "react";

interface CounterProps {
    initialValue: number;
}

export default function Counter({ initialValue }: CounterProps) {
    const [count, setCount] = useState(initialValue);

    return (
        <div
        className="
            rounded-xl border border-outline
            bg-background p-4
            text-center sm:p-6
        "
        >
        <h3 className="mb-3 text-lg font-bold">
            Contador interativo
        </h3>

        <p className="mb-4 text-sm text-muted">
            Utilize os botões para alterar o valor do contador.
        </p>

        <p
            role="status"
            aria-live="polite"
            aria-atomic="true"
            className="mb-6 text-4xl font-bold sm:text-5xl"
        >
            <span className="sr-only">
            Valor do contador:
            </span>

            {count}
        </p>

        <div
            className="
            grid grid-cols-1 gap-3
            sm:flex sm:flex-wrap
            sm:justify-center
            "
        >
            <button
            type="button"
            onClick={() => setCount((value) => value - 1)}
            className="
                min-h-11 rounded-lg
                border border-outline
                bg-control px-5 py-3
                font-medium text-white
                hover:bg-control-hover
            "
            >
            Diminuir
            </button>

            <button
            type="button"
            onClick={() => setCount(initialValue)}
            className="
                min-h-11 rounded-lg
                border border-outline
                bg-control px-5 py-3
                font-medium text-white
                hover:bg-control-hover
            "
            >
            Reiniciar
            </button>

            <button
            type="button"
            onClick={() => setCount((value) => value + 1)}
            className="
                min-h-11 rounded-lg
                bg-action px-5 py-3
                font-medium text-white
                hover:bg-action-hover
            "
            >
            Aumentar
            </button>
        </div>
        </div>
    );
}
