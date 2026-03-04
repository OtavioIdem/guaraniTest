import type { UseFormRegister, FieldErrors } from "react-hook-form";
import { Input } from "../ui/Input";
import type { RegisterFormData } from "../../types/register.types";
import type { PersonType } from "../../types/register.types";
import { maskCPF, maskCNPJ } from "../../utils/masks";

interface Props {
  personType: PersonType;
  register: UseFormRegister<RegisterFormData>;
  errors: FieldErrors<RegisterFormData>;
}

export const PersonTypeFields = ({ personType, register, errors }: Props) => {
  if (personType === "PF") {
    return (
      <Input
        label="CPF"
        {...register("cpf")}
        onChange={(e) => { e.target.value = maskCPF(e.target.value); }}
        error={errors.cpf?.message}
      />
    );
  }

  return (
    <>
      <Input
        label="CNPJ"
        {...register("cnpj")}
        onChange={(e) => { e.target.value = maskCNPJ(e.target.value); }}
        error={errors.cnpj?.message}
      />
      <Input label="Razão Social" {...register("corporateName")} error={errors.corporateName?.message} />
      <Input label="Nome Fantasia" {...register("tradeName")} error={errors.tradeName?.message} />
    </>
  );
};