import UserLinkedInService from '../../../Services/UserLinkedInService'
import CustomButton from '../../../components/Button'
import { useNavigate } from 'react-router-dom'
import LinkedInIcon from '@mui/icons-material/LinkedIn'
import { useCallback, useEffect } from 'react'

const userLinkedInService = new UserLinkedInService()

const linkedinOAuthURL = `${process.env.REACT_APP_LINKEDIN_OAUTH_URL}?response_type=code&client_id=${process.env.REACT_APP_LINKEDIN_CLIENT_ID}&redirect_uri=${encodeURIComponent(process.env.REACT_APP_LOGIN_URL as string)}&scope=openid profile email`

const LinkedInOAuth = () => {
    const navigate = useNavigate()

    const handleLogin = useCallback(
        async (code: any) => {
            const response = await userLinkedInService.linkedInUsers(code)

            if(response.status === 200) {
                localStorage.setItem('token', response.body.loginResponseDTO.token);
            }
            else {
                console.log('Error inesperado')
            }

            navigate('/home')
        },
        [navigate],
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
