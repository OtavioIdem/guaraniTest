import type { UseFormRegister, FieldErrors, Control } from "react-hook-form";
import { Controller } from "react-hook-form";
import type { RegisterFormData } from "../../types/register.types";
import { Input } from "../ui/Input";
import { Select } from "../ui/Select";
import { states } from "../../utils/states";
import { maskCEP } from "../../utils/masks";
import { useState } from "react";

interface Props {
  register: UseFormRegister<RegisterFormData>;
  errors: FieldErrors<RegisterFormData>;
  control: Control<RegisterFormData>;
  setValue: (name: keyof RegisterFormData, value: any) => void;
}

export const AddressFields = ({ register, errors, control, setValue }: Props) => {
  const [disableFields, setDisableFields] = useState(false);

  const fetchAddressByCEP = async (cep: string) => {
    try {
      const cleanCep = cep.replace(/\D/g, "");
      if (cleanCep.length !== 8) return;
      const res = await fetch(`https://viacep.com.br/ws/${cleanCep}/json/`);
      const data = await res.json();
      if (data.erro) { alert("CEP não encontrado"); return; }
      setValue("address", data.logradouro);
      setValue("district", data.bairro);
      setValue("city", data.localidade);
      setValue("state", data.uf);
      setDisableFields(true);
    } catch (err) {
      console.error("Erro ao buscar CEP:", err);
    }
  };

  return (
    <>
      <Input
        label="CEP"
        {...register("cep")}
        onChange={(e) => { e.target.value = maskCEP(e.target.value); fetchAddressByCEP(e.target.value); }}
        error={errors.cep?.message}
      />
      <Input label="Endereço" {...register("address")} error={errors.address?.message} disabled={disableFields} />
      <Input label="Número" {...register("number")} error={errors.number?.message} />
      <Input label="Complemento" {...register("complement")} disabled={disableFields} />
      <Input label="Bairro" {...register("district")} error={errors.district?.message} disabled={disableFields} />
      <Input label="Cidade" {...register("city")} error={errors.city?.message} disabled={disableFields} />

      <Controller
        control={control}
        name="state"
        render={({ field }) => (
          <Select
            label="Estado"
            options={states}
            value={field.value}
            onChange={field.onChange}
            error={errors.state?.message}
            isDisabled={disableFields}
          />
        )}
      />
    </>
  );
};