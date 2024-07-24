import { ApiRoutes } from '../helpers/routes'
import { TRegisterFullInfo } from '../hooks/useFormRegister'
import { RegisterInfoDTO } from '../models/auth'
import fetchApi from './fetchApi'

const baseUrl = `${process.env.REACT_APP_API_URL}/api/auth`

export const login = async (email: string, password: string) => {
    return fetchApi(`${baseUrl}${ApiRoutes.auth.login}`, {
        method: 'POST',
        body: JSON.stringify({ email, password }),
    })
}

export const registerUser = async (info: TRegisterFullInfo) => {
    const body: RegisterInfoDTO = {
        firstName: info.personalInfo.firstName,
        lastName: info.personalInfo.lastName,
        email: info.registerInfo.email,
        // ...
    }
    return fetchApi(`${baseUrl}${ApiRoutes.auth.register}`, {
        method: 'POST',
        body: JSON.stringify(body),
    })
}
