import { Divider } from '@mui/material'
import CustomPaper from '../../containers/Paper'
import CustomInput from '../../components/TextInput'
import { useState } from 'react'
import CustomButton from '../../components/Button'
import { useNavigate } from 'react-router-dom'
import { AppRoutes } from '../../helpers/routes'
import { validateEmail } from '../../helpers/utils'

const RecoverPasswordPage = () => {
    const [email, setEmail] = useState<string>('')
    const [error, setError] = useState<string>('')
    const navigate = useNavigate()

    const validateInfo = () => {
        const newError =
            email === ''
                ? 'Complete este campo.'
                : !validateEmail(email)
                  ? 'El email ingresado no es válido.'
                  : ''

        setError(newError)

        return newError === ''
    }

    const handleRecoverPassword = () => {
        if (!validateInfo()) return

        //send email to backend
        navigate(AppRoutes.recovery.code)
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
            <span className="text-secondary text-xl">Recuperar Contraseña</span>
            <Divider />
            <div className="flex flex-col gap-6 mt-8">
                <span className="text-primary text-base">
                    Ingresa tu dirección de correo electrónico para que podamos enviarte un código
                </span>
                <CustomInput
                    type="text"
                    label="Email"
                    placeholder="Ingrese su email"
                    name="email"
                    value={email}
                    onChange={(e) => setEmail(e.target.value)}
                    errorText={error}
                />
            </div>
            <CustomButton
                text="Ingresar"
                className="w-full mt-6"
                onClick={handleRecoverPassword}
            />
        </CustomPaper>
    )
}

export default RecoverPasswordPage
