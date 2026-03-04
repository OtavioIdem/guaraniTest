import { z } from "zod";

export type PersonType = "PF" | "PJ";

export const registerSchema = z.object({
  personType: z.enum(["PF", "PJ"]),
  fullName: z.string().min(3, "Nome completo é obrigatório"),
  email: z.string().email("Email inválido").optional(),
  phone: z.string().optional(),
  cpf: z.string().optional(),
  cnpj: z.string().optional(),
  corporateName: z.string().optional(),
  tradeName: z.string().optional(),
  cep: z.string().min(9, "CEP é obrigatório"),
  address: z.string().min(1, "Endereço é obrigatório"),
  number: z.string().min(1, "Número é obrigatório"),
  complement: z.string().optional(),
  district: z.string().min(1, "Bairro é obrigatório"),
  city: z.string().min(1, "Cidade é obrigatório"),
  state: z.string().min(2, "Estado é obrigatório"),
});

export type RegisterFormData = z.infer<typeof registerSchema>;