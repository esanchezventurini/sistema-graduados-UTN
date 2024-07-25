import { Divider } from '@mui/material'
import CustomPaper from '../../containers/Paper'
import CustomInput from '../../components/TextInput'
import CustomButton from '../../components/Button'
import { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { AppRoutes } from '../../helpers/routes'

const RecoveryCodePage = () => {
    const [code, setCode] = useState<string>('')
    const [error, setError] = useState<string>('')
    const navigate = useNavigate()

    const validateInfo = () => {
        const regex: RegExp = /^\d{6}$/

        const newError = !regex.test(code) ? 'El código no es válido' : ''

        setError(newError)

        return newError === ''
    }

    const handleSendCode = () => {
        if (!validateInfo()) return

        //send code to backend
        navigate(AppRoutes.recovery.newPassword)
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
                    Ingresa el código de verificación que enviamos a tu dirección de correo
                    electrónico
                </span>
                <CustomInput
                    type="text"
                    label="Código de verificación"
                    placeholder="Ingrese el código"
                    name="code"
                    inputProps={{ maxLength: 6 }}
                    value={code}
                    onChange={(e) => setCode(e.target.value)}
                    errorText={error}
                />
            </div>
            <CustomButton
                disabled={code.length < 6}
                text="Ingresar"
                className="w-full mt-6"
                onClick={handleSendCode}
            />
        </CustomPaper>
    )
}

export default RecoveryCodePage
