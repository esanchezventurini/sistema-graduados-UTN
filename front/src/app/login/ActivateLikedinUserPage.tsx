import { CircularProgress } from '@mui/material'
import { useCallback, useEffect } from 'react'
import LinkedInService from '../../services/LinkedInService'
import { AuthenticatedUserData, LinkedInLoginResponse } from '../../models/auth'
import { AppRoutes } from '../../helpers/routes'
import { useNavigate } from 'react-router-dom'
import useSignIn from 'react-auth-kit/hooks/useSignIn'
import { useSnackbar } from 'notistack'

const ActivateLikedinUserPage = () => {
    const navigate = useNavigate()
    const signIn = useSignIn()
    const { enqueueSnackbar } = useSnackbar()

    const handleLogin = useCallback(
        async (code: any) => {
            const response = await new LinkedInService().loginWithLinkedIn(code)
            if (response.status === 200) {
                const data = response.data as LinkedInLoginResponse
                if (data.isNewUser) {
                    navigate(AppRoutes.register, {
                        state: { linkedInUser: data.userResponseDTO },
                    })
                    localStorage.setItem('linkedinToken', data.loginResponseDTO.token)
                } else {
                    signIn({
                        auth: { token: data.loginResponseDTO.token, type: 'Bearer' },
                        userState: {
                            picture: data.loginResponseDTO.picture,
                            fullName: data.loginResponseDTO.fullName,
                        } as AuthenticatedUserData,
                    })
                    navigate(AppRoutes.home)
                }
            } else {
                enqueueSnackbar('Error inesperado', {
                    variant: 'error',
                    autoHideDuration: 6000,
                })
                navigate(AppRoutes.login)
            }
        },
        [navigate, signIn, enqueueSnackbar],
    )

    const handleLinkedInCallback = useCallback(() => {
        const queryString = window.location.search
        const urlParams = new URLSearchParams(queryString)
        const code = urlParams.get('code')
        if (code) handleLogin(code)
    }, [handleLogin])

    useEffect(() => {
        handleLinkedInCallback()
    }, [handleLinkedInCallback])

    return (
        <div className="flex flex-col justify-center items-center w-full h-full gap-16">
            <span className="text-2xl">Sincronizando con LinkedIn...</span>
            <CircularProgress size={128} />
        </div>
    )
}

export default ActivateLikedinUserPage
