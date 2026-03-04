
export const isValidCpf = (cpf: string) => {
    cpf = cpf.replace(/\D/g, "");

    if(cpf.length !== 11 || /^(\d)\1+$/.test(cpf))
        return false

    return true;
}

export const isValidCnpj = (cnpj:string) => {
    cnpj = cnpj.replace(/\D/g, "")

    return cnpj.length !== 14 ? false : true
}