import CustomButton from '../../../components/Button'
import { useNavigate } from 'react-router-dom'
import LinkedInIcon from '@mui/icons-material/LinkedIn'
import { useCallback, useEffect } from 'react'
import { AppRoutes } from '../../../helpers/routes'
import useSignIn from 'react-auth-kit/hooks/useSignIn'
import { useSnackbar } from 'notistack'
import LinkedInService from '../../../servicesOLD/linkedInService'

const linkedinOAuthURL = `${process.env.REACT_APP_LINKEDIN_OAUTH_URL}?response_type=code&client_id=${process.env.REACT_APP_LINKEDIN_CLIENT_ID}&redirect_uri=${encodeURIComponent(process.env.REACT_APP_LOGIN_URL as string)}&scope=openid profile email`

const LinkedInOAuth = () => {
    const navigate = useNavigate()
    const signIn = useSignIn()
    const { enqueueSnackbar } = useSnackbar()

    const handleLogin = useCallback(
        async (code: any) => {
            const response = await new LinkedInService().loginWithLinkedIn(code)
            if (response.status === 200) {
                signIn({
                    auth: { token: response.data.token, type: 'Bearer' },
                    userState: { name: 'example' },
                })
            } else {
                enqueueSnackbar('Error inesperado', {
                    variant: 'error',
                    autoHideDuration: 6000,
                })
            }
            navigate(AppRoutes.home)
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

    const handleNavigate = () => {
        window.location.href = linkedinOAuthURL
    }

    return (
        <div>
            <CustomButton
                text="Ingresar con LinkedIn"
                onClick={handleNavigate}
                className="w-full mt-2 bg-linkedin hover:bg-hoverLinkedin"
                startIcon={<LinkedInIcon sx={{ width: '1.5rem', height: '1.5rem' }} />}
            />
        </div>
    )
}

export default LinkedInOAuth
