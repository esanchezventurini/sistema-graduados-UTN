import { ApiRoutes } from '../helpers/routes'
import { TRegisterFullInfo } from '../hooks/useFormRegister'
import { RegisterInfoDTO } from '../models/auth'
import fetchApi from './fetchApi'

const baseUrl = `${process.env.REACT_APP_API_URL}/api/auth`

class AuthService {
    login = async (email: string, password: string) => {
        return fetchApi(`${baseUrl}${ApiRoutes.auth.login}`, {
            method: 'POST',
            body: JSON.stringify({ email, password }),
        })
    }

    registerUser = async (info: TRegisterFullInfo) => {
        return fetchApi(`${baseUrl}${ApiRoutes.auth.register}`, {
            method: 'POST',
            body: JSON.stringify(new RegisterInfoDTO(info)),
        })
    }
}

export default AuthService
