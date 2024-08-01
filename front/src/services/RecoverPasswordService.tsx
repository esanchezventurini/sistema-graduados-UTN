import fetchApi from './fetchApi'

const baseUrl = `${process.env.REACT_APP_API_URL}/api/passwordRecover`

class RecoverPasswordService {
    forgotPassword = async (email: string) => {
        return fetchApi(`${baseUrl}/forgotPassword?email=${encodeURIComponent(email)}`, {
            method: 'POST',
        })
    }

    resetPassword = async (email: string, code: string) => {
        return fetchApi(`${baseUrl}/checkResetPassword`, {
            method: 'POST',
            body: JSON.stringify({ email, token: code }),
        })
    }

    updatePassword = async (email: string, code: string, newPassword: string) => {
        return fetchApi(`${baseUrl}`, {
            method: 'PATCH',
            body: JSON.stringify({ email, token: code, newPassword }),
        })
    }

    activateUser = async (token: string) => {
        return fetchApi(`${baseUrl}/activateUser?token=${encodeURIComponent(token)}`, {
            method: 'POST',
        })
    }
}

export default RecoverPasswordService
