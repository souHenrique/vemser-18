"use client";

import Link from "next/link";
import { usePathname } from "next/navigation";
import type { ReactNode } from "react";

interface NavLinkProps {
    href: string;
    children: ReactNode;
}

export default function NavLink({ href, children }: NavLinkProps) {
    const pathName = usePathname();

    const isActive = pathName === href;

    return (
        <Link
        href={href}
        aria-current={isActive ? "page" : undefined}
        className={`
            inline-flex min-h-11 items-center
            rounded-md px-3 py-2
            text-sm font-medium
            hover:bg-surface
            hover:underline
            ${
            isActive
                ? "font-bold text-primary underline underline-offset-4"
                : "text-muted"
            }
        `}
        >
            {children}
        </Link>
    );
}