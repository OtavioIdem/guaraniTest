import { z } from "zod";
import { isValidCpf, isValidCnpj } from "../utils/cpfCnpjValidator";

export const registerSchema = z.object({
  fullName: z.string().min(3).refine(v => v.trim().split(" ").length >= 2, {
    message: "Informe nome e sobrenome"
  }),
  email: z.string().email().optional().or(z.literal("")),
  phone: z.string().optional(),
  cep: z.string().min(9),
  address: z.string().min(1),
  number: z.string().min(1),
  complement: z.string().optional(),
  district: z.string().min(1),
  state: z.string().min(2),
  city: z.string().min(1),
  personType: z.enum(["PF", "PJ"]),
  cpf: z.string().optional(),
  cnpj: z.string().optional(),
  corporateName: z.string().optional(),
  tradeName: z.string().optional()
}).superRefine((data, ctx) => {
  if (data.personType === "PF") {
    if (!data.cpf || !isValidCpf(data.cpf)) {
      ctx.addIssue({ path: ["cpf"], code: z.ZodIssueCode.custom, message: "CPF inválido" });
    }
  }
  if (data.personType === "PJ") {
    if (!data.cnpj || !isValidCnpj(data.cnpj)) {
      ctx.addIssue({ path: ["cnpj"], code: z.ZodIssueCode.custom, message: "CNPJ inválido" });
    }
  }
});