import { ApiRoutes } from '../helpers/routes'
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

    pruebaCSRF = async () => {
        return fetchApi(`${baseUrl}/prueba`, {
            method: 'POST',
        })
    }

    activateUser = async (token: string | undefined) => {
        return fetchApi(`${baseUrl}/activate-User`, {
            method: 'POST',
            body: JSON.stringify({token}),
        })
    }
}

export default UserService
