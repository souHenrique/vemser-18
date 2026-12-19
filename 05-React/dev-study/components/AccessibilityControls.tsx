"use client";

import { useEffect, useSyncExternalStore } from "react";

const storageKey = "devstudy:accessibility";
const defaultSettings = "100:0";
const minFontSize = 75;
const maxFontSize = 200;
const fontStep = 25;
const buttonClasses =
  "min-h-11 rounded-lg border border-outline bg-control px-3 py-1 text-sm font-semibold hover:bg-control-hover";

let unsavedSettings: string | undefined;

function readSettings() {
  if (unsavedSettings !== undefined) {
    return unsavedSettings;
  }

  try {
    return window.localStorage.getItem(storageKey) ?? defaultSettings;
  } catch {
    return defaultSettings;
  }
}

function subscribe(onChange: () => void) {
  window.addEventListener(storageKey, onChange);
  window.addEventListener("storage", onChange);
  return () => {
    window.removeEventListener(storageKey, onChange);
    window.removeEventListener("storage", onChange);
  };
}

function saveSettings(fontSize: number, highContrast: boolean) {
  const settings = `${fontSize}:${highContrast ? 1 : 0}`;
  try {
    window.localStorage.setItem(storageKey, settings);
    unsavedSettings = undefined;
  } catch {
    unsavedSettings = settings;
  }
  window.dispatchEvent(new Event(storageKey));
}

export default function AccessibilityControls() {
  const settings = useSyncExternalStore(subscribe, readSettings, () => defaultSettings);
  const [savedFontSize, savedContrast] = settings.split(":");
  const parsedSize = Number(savedFontSize);
  const isSupportedSize =
    parsedSize >= minFontSize && parsedSize <= maxFontSize && parsedSize % fontStep === 0;
  const fontSize = isSupportedSize ? parsedSize : 100;
  const highContrast = savedContrast === "1";

  useEffect(() => {
    const root = document.documentElement;
    root.style.fontSize = fontSize === 100 ? "" : `${fontSize}%`;
    root.toggleAttribute("data-high-contrast", highContrast);
  }, [fontSize, highContrast]);

  function changeFontSize(delta: number) {
    const nextSize = fontSize + delta;
    if (nextSize >= minFontSize && nextSize <= maxFontSize) {
      saveSettings(nextSize, highContrast);
    }
  }

  return (
    <div className="fixed bottom-4 left-4 z-40">
      <button
        type="button"
        aria-label="Opções de acessibilidade"
        popoverTarget="opcoes-acessibilidade"
        className="grid size-12 place-items-center rounded-full border border-outline bg-control text-foreground shadow-lg hover:bg-control-hover"
      >
        <svg
          aria-hidden="true"
          viewBox="0 0 24 24"
          fill="none"
          stroke="currentColor"
          strokeWidth="2"
          strokeLinecap="round"
          className="size-6"
        >
          <circle cx="12" cy="4" r="1.5" />
          <path d="M4 8h16M12 8v6m0 0-4 6m4-6 4 6" />
        </svg>
      </button>
      <div
        id="opcoes-acessibilidade"
        popover="auto"
        role="group"
        aria-labelledby="titulo-acessibilidade"
        className="fixed inset-auto bottom-18 left-4 m-0 max-h-[calc(100dvh_-_5.5rem)] max-w-[calc(100%_-_2rem)] overflow-auto rounded-xl border border-outline bg-surface p-4 text-foreground shadow-lg"
      >
        <p id="titulo-acessibilidade" className="mb-3 font-semibold">
          Acessibilidade
        </p>
        <div className="flex flex-wrap items-center gap-2">
          <button
            type="button"
            className={`${buttonClasses} aria-disabled:cursor-default aria-disabled:text-muted`}
            aria-label="A−, diminuir tamanho da fonte"
            aria-disabled={fontSize === minFontSize}
            onClick={() => changeFontSize(-fontStep)}
          >
            A−
          </button>
          <span role="status" aria-atomic="true" className="text-sm tabular-nums">
            <span className="sr-only">Tamanho da fonte: </span>
            {fontSize}%
          </span>
          <button
            type="button"
            className={`${buttonClasses} aria-disabled:cursor-default aria-disabled:text-muted`}
            aria-label="A+, aumentar tamanho da fonte"
            aria-disabled={fontSize === maxFontSize}
            onClick={() => changeFontSize(fontStep)}
          >
            A+
          </button>
          <button
            type="button"
            className={`${buttonClasses} aria-pressed:border-accent aria-pressed:text-accent aria-pressed:underline`}
            aria-pressed={highContrast}
            onClick={() => saveSettings(fontSize, !highContrast)}
          >
            Alto contraste
          </button>
        </div>
      </div>
    </div>
  );
}
