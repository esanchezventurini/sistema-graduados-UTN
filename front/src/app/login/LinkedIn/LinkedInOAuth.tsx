import UserService from '../../Services/UserService'
import CustomButton from '../../../components/CustomButton'
import { useNavigate } from 'react-router-dom'
import LinkedInIcon from '@mui/icons-material/LinkedIn'

const userService = new UserService()

const LINKEDIN_CLIENT_SECRET = ''
const LINKEDIN_CLIENT_ID = ''
const LINKEDIN_CALLBACK_URL = 'http://localhost:3000/login'
const linkedinOAuthURL = `https://www.linkedin.com/oauth/v2/authorization?response_type=code&client_id=${LINKEDIN_CLIENT_ID}&redirect_uri=${encodeURIComponent(
    LINKEDIN_CALLBACK_URL,
)}&scope=openid profile`

const LinkedInOAuth = () => {
    const navigate = useNavigate()

    const handleLogin = async (code: any) => {
        const response = await userService.linkedInUsers(code)
        console.log(response)
        navigate('/home')
    }

    const handleLinkedInCallback = () => {
        const queryString = window.location.search
        const urlParams = new URLSearchParams(queryString)
        const code = urlParams.get('code')
        if (code) handleLogin(code)
    }

    return (
        <div>
            <CustomButton
                text="Iniciar Sesión con LinkedIn"
                onClick={handleLinkedInCallback}
                className="w-full mt-2 bg-linkedIn hover:bg-hoverLinkedIn"
                startIcon={<LinkedInIcon sx={{ width: '1.5rem', height: '1.5rem' }} />}
            />
        </div>
    )
}

export default LinkedInOAuth
