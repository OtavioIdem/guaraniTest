import type { UseFormRegister, FieldErrors } from "react-hook-form";
import { Input } from "../ui/Input";
import type { RegisterFormData } from "../../types/register.types";
import { maskPhone } from "../../utils/masks";

interface Props {
  register: UseFormRegister<RegisterFormData>;
  errors: FieldErrors<RegisterFormData>;
}

export const GeneralFields = ({ register, errors }: Props) => (
  <>
    <Input
      label="Nome Completo"
      {...register("fullName")}
      error={errors.fullName?.message}
    />

    <Input
      label="Email"
      {...register("email")}
      error={errors.email?.message}
    />

    <Input
      label="Telefone"
      {...register("phone")}
      onChange={(e) => {
        e.target.value = maskPhone(e.target.value);
      }}
      error={errors.phone?.message}
    />
  </>
);