import { ChangeEvent, useContext, useEffect, useState } from 'react'
import { CircularProgress, Divider } from '@mui/material'
import CustomPaper from '../../containers/Paper'
import CustomInput from '../../components/TextInput'
import CustomButton from '../../components/Button'
import { validateEmail, validatePassword } from '../../helpers/utils'
import { RegisterContext } from '../../context/RegisterContext'
import { TRegisterInfo } from '../../hooks/useFormRegister'
import { RegisterFormInfoTypes } from '../../helpers/enums'
import AuthService from '../../services/AuthService'
import { useSnackbar } from 'notistack'
import { VerifyExistenceResponse } from '../../models/auth'
import { UserDTO } from '../../models/users'
import { Tooltip } from 'react-tooltip'
import { PasswordTooltip } from '../../components/Tooltip'

const DEFAULT_ERRORS: TRegisterInfo = {
    email: '',
    password: '',
    repeatPassword: '',
    dni: '',
}

interface Props {
    handleContinue: () => void
    linkedInUser?: UserDTO
}
const RegisterForm = ({ handleContinue, linkedInUser }: Props) => {
    const [pending, setPending] = useState<boolean>(false)
    const [errors, setErrors] = useState<TRegisterInfo>(DEFAULT_ERRORS)
    const { registerInfo, saveInfo } = useContext(RegisterContext)
    const { enqueueSnackbar } = useSnackbar()

    const handleOnChange = (event: ChangeEvent<HTMLInputElement>) => {
        const newInfo = { ...registerInfo, [event.target.name]: event.target.value }
        saveInfo(RegisterFormInfoTypes.Register, newInfo)
    }

    const handleButtonDisabled = () => {
        if (linkedInUser) return registerInfo.email === '' || registerInfo.dni === '' || pending
        return Object.values(registerInfo).some((x) => x === '') || pending
    }

    useEffect(() => {
        if (linkedInUser) {
            const newInfo = {
                ...registerInfo,
                email: linkedInUser.email,
            }
            saveInfo(RegisterFormInfoTypes.Register, newInfo)
        }
    }, [linkedInUser, saveInfo, registerInfo])

    const validateInfo = () => {
        const newErrors = {
            email: validateEmail(registerInfo.email) ? '' : 'El email ingresado no es válido.',
            password:
                !linkedInUser && !validatePassword(registerInfo.password)
                    ? 'La contraseña no es válida'
                    : '',
            repeatPassword:
                registerInfo.password === registerInfo.repeatPassword
                    ? ''
                    : 'Las contraseñas no coinciden.',
            dni:
                registerInfo.dni.length < 8 || registerInfo.dni.length > 8
                    ? 'El DNI debe estar compuesto únicamente por 8 caracteres numéricos'
                    : '',
        }

        setErrors(newErrors)
        return Object.values(newErrors).every((x) => x === '')
    }

    const handleSubmit = async () => {
        if (!validateInfo()) return

        setPending(true)
        const response = await new AuthService().verifyExistence(registerInfo)
        setPending(false)

        setPending(false)

        if (response.status !== 200) {
            enqueueSnackbar('Error en la solicitud.', {
                variant: 'error',
                autoHideDuration: 6000,
            })
        } else {
            const data: VerifyExistenceResponse = response.data
            const newErrors = {
                password: '',
                repeatPassword: '',
                dni: !data.dniAvailable ? 'Ya existe una cuenta asociada al DNI ingresado' : '',
                email:
                    !data.emailAvailable && !linkedInUser
                        ? 'Ya existe una cuenta asociada al email ingresado'
                        : '',
            }
            setErrors(newErrors)
            if (Object.values(newErrors).every((x) => x === '')) {
                handleContinue()
            }
        }
    }

    return (
        <>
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
                        disabled={Boolean(linkedInUser)}
                    />
                    <CustomInput
                        type="text"
                        label="DNI"
                        placeholder="Ingrese su DNI"
                        name="dni"
                        value={registerInfo.dni}
                        onChange={handleOnChange}
                        errorText={errors.dni}
                    />
                    {!linkedInUser && (
                        <CustomInput
                            type="password"
                            label="Contraseña"
                            placeholder="Ingrese su contraseña"
                            name="password"
                            value={registerInfo.password}
                            onChange={handleOnChange}
                            errorText={errors.password}
                            className="tooltip"
                        />
                    )}
                    {!linkedInUser && (
                        <CustomInput
                            type="password"
                            label="Repetir contraseña"
                            placeholder="Repita su contraseña"
                            name="repeatPassword"
                            value={registerInfo.repeatPassword}
                            onChange={handleOnChange}
                            errorText={errors.repeatPassword}
                            className="tooltip"
                        />
                    )}
                </div>
                <CustomButton
                    className="w-full mt-6 h-[36px]"
                    onClick={handleSubmit}
                    disabled={handleButtonDisabled()}
                >
                    {!pending ? (
                        'Continuar'
                    ) : (
                        <CircularProgress
                            className="text-primary"
                            size={24}
                        />
                    )}
                </CustomButton>
            </CustomPaper>
            <Tooltip
                anchorSelect=".tooltip"
                place="right"
                className="shadow-custom bg-secondary text-white rounded-md w-[300px]"
            >
                <PasswordTooltip />
            </Tooltip>
        </>
    )
}

export default RegisterForm
