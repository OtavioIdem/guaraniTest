import axios from "axios"


export const getCompanyByCnpj = async (cnpj:string) => {
    const { data } = await axios.get(`https://www.receitaws.com.br/v1/cnpj/${cnpj}`);

    return data
}