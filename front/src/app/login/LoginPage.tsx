import { Divider } from '@mui/material'
import CustomInput from '../../components/TextInput'
import CustomPaper from '../../containers/Paper'
import CustomButton from '../../components/Button'
import { useNavigate } from 'react-router-dom'
import { useState } from 'react'
import LinkedInOAuth from './LinkedIn/LinkedInOAuth'

const LoginPage = () => {
    const navigate = useNavigate()
    const [email, setEmail] = useState<string>('')
    const [password, setPassword] = useState<string>('')

    const handleLogin = () => {
        navigate('/home')
    }

    return (
        <CustomPaper className="absolute top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 w-[450px] py-6">
            <div className="flex items-center justify-center gap-6 px-2 mb-8 w-[85%]">
                <img
                    src="/logo.png"
                    alt="logo"
                    className="h-[60px]"
                />
                <span className="text-primary font-semibold text-xl">
                    Sistema de seguimiento de graduados
                </span>
            </div>
            <span className="text-secondary text-xl">Iniciar Sesión</span>
            <Divider />
            <div className="flex flex-col gap-6 mt-8">
                <CustomInput
                    type="text"
                    label="Email"
                    placeholder="Ingrese su email"
                    name="email"
                    value={email}
                    onChange={(e) => setEmail(e.target.value)}
                />
                <CustomInput
                    type="password"
                    label="Contraseña"
                    placeholder="Ingrese su contraseña"
                    name="password"
                    value={password}
                    onChange={(e) => setPassword(e.target.value)}
                />
            </div>
            <CustomButton
                text="Ingresar"
                className="w-full mt-6"
                onClick={handleLogin}
            />

            <div className="flex flex-col gap-2 mt-4">
                <div className="flex gap-2">
                    <span>¿Olvidaste la contraseña?</span>
                    <span
                        className="text-primary cursor-pointer underline"
                        onClick={() => navigate('/recover-password')}
                    >
                        Recuperala acá
                    </span>
                </div>
                <div className="flex items-center justify-center gap-6 px-2 mt-4">
                    <Divider className="flex w-[44%]" />
                    <span className="text-primary">o</span>
                    <Divider className="flex w-[44%]" />
                </div>
                <LinkedInOAuth />
                <div className="flex items-center justify-center gap-2 mt-2">
                    <span>¿Sos nuevo?</span>
                    <span
                        className="text-center text-primary cursor-pointer underline"
                        onClick={() => navigate('/register')}
                    >
                        Registrate acá
                    </span>
                </div>
            </div>
        </CustomPaper>
    )
}

export default LoginPage
