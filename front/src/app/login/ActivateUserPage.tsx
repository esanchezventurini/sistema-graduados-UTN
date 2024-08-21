import { useEffect } from 'react'
import { useNavigate, useParams } from 'react-router-dom'
import RecoverPasswordService from '../../services/RecoverPasswordService'
import { CircularProgress } from '@mui/material'
import useSignIn from 'react-auth-kit/hooks/useSignIn'
import { AuthenticatedUserData } from '../../models/auth'
import { AppRoutes } from '../../helpers/routes'
import { useSnackbar } from 'notistack'

const ActivateUserPage = () => {
    const navigate = useNavigate()
    const signIn = useSignIn()
    const { enqueueSnackbar } = useSnackbar()
    const { token } = useParams<{ token: string }>()

    useEffect(() => {
        if (token != null) {
            new RecoverPasswordService().activateUser(token).then((response) => {
                if (response.ok) {
                    const userData = response.data
                    signIn({
                        auth: { token: userData.token, type: 'Bearer' },
                        userState: {
                            picture: userData.picture,
                            fullName: userData.fullName,
                        } as AuthenticatedUserData,
                    })
                    navigate(AppRoutes.home)
                } else if(response.status === 401) {
                    localStorage.setItem('error', '1')

                    navigate(AppRoutes.home)
                } else {
                    enqueueSnackbar(response.statusText, {
                        variant: 'error',
                        autoHideDuration: 6000,
                    })
                    console.error('Error activating user:', response)
                }
            })
        }
    }, [navigate, token, enqueueSnackbar, signIn])

    return (
        <div className="flex flex-col justify-center items-center w-full h-full gap-16">
            <span className="text-2xl">Validando usuario...</span>
            <CircularProgress size={128} />
        </div>
    )
}

export default ActivateUserPage
