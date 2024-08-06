import { ApiRoutes } from '../helpers/routes'
import { TRegisterFullInfo } from '../hooks/useFormRegister'
import { RegisterInfoDTO } from '../models/auth'
import fetchApi from './fetchApi'

const baseUrl = `${process.env.REACT_APP_API_URL}/api/users`

class UserService {
    getCurrentUser = async () => {
        return fetchApi(`${baseUrl}${ApiRoutes.users.me}`, {
            method: 'GET',
        })
    }

    getAllUsers = async () => {
        return fetchApi(`${baseUrl}${ApiRoutes.users.getAll}`, {
            method: 'GET',
        })
    }

    getUserById = async (userId: string) => {
        return fetchApi(`${baseUrl}${ApiRoutes.users.getById.replace(':userId', userId)}`, {
            method: 'GET',
        })
    }

    updateUser = async (info: TRegisterFullInfo) => {
        const linkedinToken = localStorage.getItem('linkedinToken')
        return fetchApi(`${baseUrl}${ApiRoutes.users.update}`, {
            method: 'PUT',
            body: JSON.stringify(new RegisterInfoDTO(info)),
            headers: linkedinToken
                ? {
                      Authorization: `Bearer ${linkedinToken}`,
                  }
                : {},
        })
    }

    pruebaCSRF = async () => {
        return fetchApi(`${baseUrl}/prueba`, {
            method: 'POST',
        })
    }
}

export default UserService
