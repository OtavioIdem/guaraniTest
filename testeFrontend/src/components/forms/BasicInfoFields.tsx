import type { UseFormRegister, FieldErrors } from "react-hook-form";
import { Input } from "../ui/Input";
import InputMask from "react-input-mask";
import type { RegisterFormData } from "../../types/register.types";

interface Props {
  register: UseFormRegister<RegisterFormData>;
  errors: FieldErrors<RegisterFormData>;
}

export const BasicInfoFields = ({ register, errors }: Props) => {
  return (
    <>
      <Input
        label="Nome Completo"
        placeholder="Digite seu nome completo"
        {...register("fullName")}
        error={errors.fullName?.message}
      />

      <Input
        label="Email"
        placeholder="Digite seu email (opcional)"
        {...register("email")}
        error={errors.email?.message}
      />

      <InputMask mask="(99) 99999-9999" {...register("phone")}>
        {(inputProps: any) => (
          <Input
            label="Telefone (opcional)"
            placeholder="(XX) XXXXX-XXXX"
            {...inputProps}
            error={errors.phone?.message}
          />
        )}
      </InputMask>
    </>
  );
};