import type { InputHTMLAttributes } from "react";

interface Props extends InputHTMLAttributes<HTMLInputElement> {
  label: string;
  error?: string;
}

export const Input = ({ label, error, ...props }: Props) => {
  return (
    <div className="mb-4">
      <label className="block text-green-800 font-semibold mb-1">{label}</label>
      <input
        {...props}
        className={`w-full border rounded-md px-3 py-2 focus:outline-none focus:ring-2 focus:ring-green-500 ${
          error ? "border-red-500" : "border-green-300"
        }`}
      />
      {error && <p className="text-red-500 mt-1 text-sm">{error}</p>}
    </div>
  );
};