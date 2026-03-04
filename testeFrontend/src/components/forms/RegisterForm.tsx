import { useForm, Controller } from "react-hook-form";
import { PersonTypeFields } from "./PersonTypeFields";
import { AddressFields } from "./AddressFields";
import { Input } from "../ui/Input";
import { Select } from "../ui/Select";
import { states } from "../../utils/states";
import type { RegisterFormData } from "../../types/register.types";
import { useState } from "react";

export const RegisterForm = () => {
  const {
    register,
    handleSubmit,
    control,
    setValue,
    formState: { errors },
  } = useForm<RegisterFormData>({
    defaultValues: {
      personType: "PJ",
    },
  });

  const [personType, setPersonType] = useState<"PF" | "PJ">("PJ");

  const onSubmit = (data: RegisterFormData) => {
    console.log("Form Data:", data);
    alert("Cadastro enviado com sucesso!");
  };

  return (
    <form
      onSubmit={handleSubmit(onSubmit)}
      className="max-w-xl mx-auto p-6 bg-white shadow-md rounded-md border border-green-200"
    >
      <h2 className="text-2xl font-bold text-green-700 mb-4">
        Cadastro de Usuário
      </h2>

      <div className="flex gap-6 mb-4">
        <label className="flex items-center gap-2 text-green-800">
          <input
            type="radio"
            value="PF"
            checked={personType === "PF"}
            onChange={() => setPersonType("PF")}
            className="accent-green-500"
          />
          Pessoa Física
        </label>
        <label className="flex items-center gap-2 text-green-800">
          <input
            type="radio"
            value="PJ"
            checked={personType === "PJ"}
            onChange={() => setPersonType("PJ")}
            className="accent-green-500"
          />
          Pessoa Jurídica
        </label>
      </div>

      <PersonTypeFields
        personType={personType}
        register={register}
        errors={errors}
      />

      <div className="mt-4">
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
          error={errors.phone?.message}
        />
      </div>

      <div className="mt-4">
        <AddressFields
          register={register}
          errors={errors}
          control={control}
          setValue={setValue}
        />
      </div>

      <button
        type="submit"
        className="mt-6 w-full bg-green-600 text-white py-2 rounded-md hover:bg-green-700 transition-colors"
      >
        Enviar
      </button>
    </form>
  );
};