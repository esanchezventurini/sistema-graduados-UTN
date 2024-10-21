import { Divider } from '@mui/material'
import CustomPaper from '../../containers/Paper'
import CustomInput from '../../components/TextInput'
import CustomButton from '../../components/Button'
import { useState } from 'react'
import RecoverPasswordService from '../../services/RecoverPasswordService'
import { useSnackbar } from 'notistack'
import useRecoverPassword from '../../hooks/useRecoverPassword'
import { RecoverAccountPage } from './RecoverPasswordPage'

interface Props {
    handleContinue: (page: RecoverAccountPage) => void
}

const RecoveryCode = ({ handleContinue }: Props) => {
    const [userCode, setUserCode] = useState<string>('')
    const [error, setError] = useState<string>('')
    const { enqueueSnackbar } = useSnackbar()
    const { email, setCode } = useRecoverPassword()

    const validateInfo = () => {
        const regex: RegExp = /^\d{6}$/

        const newError = !regex.test(userCode) ? 'El código no es válido' : ''

        setError(newError)

        return newError === ''
    }

    const handleSendCode = async () => {
        if (!validateInfo()) return

        const response = await new RecoverPasswordService().resetPassword(email, userCode)
        if (response.status === 200) {
            if (!response.data) {
                setError('El código no es válido')
            } else {
                setCode(userCode)
                handleContinue(RecoverAccountPage.NEW_PASSWORD)
            }
        } else {
            enqueueSnackbar('Error inesperado', {
                variant: 'error',
                autoHideDuration: 6000,
            })
        }
    }

    return (
        <CustomPaper className="absolute top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 w-[350px] md:w-[450px] py-6">
            <div className="flex items-center justify-center gap-3 md:gap-6 px-2 mb-4 md:mb-8 w-[85%]">
                <img
                    src="/logo.png"
                    alt="logo"
                    className="h-[45px] md:h-[60px]"
                />
                <span className="text-primary font-semibold text-base md:text-xl">
                    Sistema de seguimiento de graduados
                </span>
            </div>
            <span className="text-secondary text-base md:text-xl">Recuperar Contraseña</span>
            <Divider />
            <div className="flex flex-col gap-3 md:gap-6 mt-4 md:mt-8">
                <span className="text-primary text-sm md:text-base">
                    Ingresá el código de verificación que enviamos a tu dirección de correo
                    electrónico
                </span>
                <CustomInput
                    type="text"
                    label="Código de verificación"
                    placeholder="Ingresá el código"
                    name="code"
                    inputProps={{ maxLength: 6 }}
                    value={userCode}
                    onChange={(e) => setUserCode(e.target.value)}
                    errorText={error}
                />
            </div>
            <CustomButton
                disabled={userCode.length < 6}
                text="Continuar"
                className="w-full mt-3 md:mt-6"
                onClick={handleSendCode}
            />
        </CustomPaper>
    )
}

export default RecoveryCode
