interface Option {
  label: string;
  value: string;
}

interface Props {
  label: string;
  options: Option[];
  value?: string;
  onChange: (value: string) => void;
  error?: string;
  isDisabled?: boolean;
}

export const Select = ({
  label,
  options,
  value,
  onChange,
  error,
  isDisabled = false,
}: Props) => {
  return (
    <div className="mb-4">
      <label className="block text-green-800 font-semibold mb-1">{label}</label>
      <select
        value={value}
        onChange={(e) => onChange(e.target.value)}
        disabled={isDisabled}
        className={`w-full border rounded-md px-3 py-2 focus:outline-none focus:ring-2 focus:ring-green-500 ${
          error ? "border-red-500" : "border-green-300"
        } ${isDisabled ? "bg-gray-100 cursor-not-allowed" : "bg-white"}`}
      >
        <option value="">Selecione...</option>
        {options.map((opt) => (
          <option key={opt.value} value={opt.value}>
            {opt.label}
          </option>
        ))}
      </select>
      {error && <p className="text-red-500 mt-1 text-sm">{error}</p>}
    </div>
  );
};