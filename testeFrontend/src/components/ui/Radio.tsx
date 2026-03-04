import type { FC, InputHTMLAttributes } from "react";

interface Props extends InputHTMLAttributes<HTMLInputElement> {
  label: string;
}

export const Radio: FC<Props> = ({ label, ...rest }) => {
  return (
    <label className="flex items-center gap-2 cursor-pointer">
      <input type="radio" {...rest} />
      <span>{label}</span>
    </label>
  );
};