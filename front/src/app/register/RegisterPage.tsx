import { ChangeEvent, useContext, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { CircularProgress, Divider } from '@mui/material'
import CustomPaper from '../../containers/Paper'
import CustomInput from '../../components/TextInput'
import CustomButton from '../../components/Button'
import { AppRoutes } from '../../helpers/routes'
import { validateEmail } from '../../helpers/utils'
import { RegisterContext } from '../../context/RegisterContext'
import { RegisterFormInfoTypes, TRegisterInfo } from '../../hooks/useFormRegister'

const DEFAULT_ERRORS: TRegisterInfo = {
    email: '',
    password: '',
    repeatPassword: '',
}

const RegisterPage = () => {
    const navigate = useNavigate()
    const [pending, setPending] = useState<boolean>(false)
    const [errors, setErrors] = useState<TRegisterInfo>(DEFAULT_ERRORS)
    const { registerInfo, saveInfo } = useContext(RegisterContext)

    const handleOnChange = (event: ChangeEvent<HTMLInputElement>) => {
        const newInfo = { ...registerInfo, [event.target.name]: event.target.value }
        saveInfo(RegisterFormInfoTypes.Register, newInfo)
    }

    const validateInfo = () => {
        const newErrors = {
            email: validateEmail(registerInfo.email) ? '' : 'El email ingresado no es válido.',
            password: '',
            repeatPassword:
                registerInfo.password === registerInfo.repeatPassword
                    ? ''
                    : 'Las contraseñas no coinciden.',
        }

        setErrors(newErrors)
        return Object.values(newErrors).every((x) => x === '')
    }

    const handleSubmit = () => {
        if (!validateInfo()) return

        setPending(true)
        setTimeout(() => {
            navigate(AppRoutes.register.form)
            setPending(false)
        }, 2000)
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
            <span className="text-secondary text-xl">Registro de usuario</span>
            <Divider />
            <div className="flex flex-col gap-6 mt-8">
                <CustomInput
                    type="text"
                    label="Email"
                    placeholder="Ingrese su email"
                    name="email"
                    value={registerInfo.email}
                    onChange={handleOnChange}
                    errorText={errors.email}
                    error={errors.email !== ''}
                />
                <CustomInput
                    type="password"
                    label="Contraseña"
                    placeholder="Ingrese su contraseña"
                    name="password"
                    value={registerInfo.password}
                    onChange={handleOnChange}
                    errorText={errors.password}
                />
                <CustomInput
                    type="password"
                    label="Repetir contraseña"
                    placeholder="Repita su contraseña"
                    name="repeatPassword"
                    value={registerInfo.repeatPassword}
                    onChange={handleOnChange}
                    errorText={errors.repeatPassword}
                />
            </div>
            {!pending ? (
                <CustomButton
                    text="Continuar"
                    className="w-full mt-6 h-[36px]"
                    onClick={handleSubmit}
                    disabled={Object.values(registerInfo).some((x) => x === '')}
                />
            ) : (
                <CustomButton
                    className="w-full mt-6 h-[36px]"
                    disabled
                >
                    <CircularProgress
                        className="text-primary"
                        size={24}
                    />
                </CustomButton>
            )}
        </CustomPaper>
    )
}

export default RegisterPage
