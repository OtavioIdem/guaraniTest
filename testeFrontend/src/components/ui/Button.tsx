import type { ButtonHTMLAttributes, FC } from "react";

interface Props extends ButtonHTMLAttributes<HTMLButtonElement> {
  children: React.ReactNode;
}

export const Button = ({ children, ...rest }: Props) => {
  return (
    <button
      {...rest}
      className="bg-blue-600 text-white py-2 rounded hover:bg-blue-700 transition-colors"
    >
      {children}
    </button>
  );
};