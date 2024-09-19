import { ApiRoutes } from '../helpers/routes'
import fetchApi from './fetchApi'

const baseUrl = `${process.env.REACT_APP_API_URL}`

class UtilitiesService {
    validateCredential = async (token: string) => {
        return fetchApi(
            `${baseUrl}${ApiRoutes.utilities.validateCredential.replace(':token', token)}`,
            {
                method: 'GET',
            },
        )
    }
}

export default UtilitiesService
