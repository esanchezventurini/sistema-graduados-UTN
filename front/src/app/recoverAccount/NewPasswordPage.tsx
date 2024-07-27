import { ChangeEvent, useState } from 'react'
import CustomPaper from '../../containers/Paper'
import { Divider } from '@mui/material'
import CustomInput from '../../components/TextInput'
import CustomButton from '../../components/Button'
import { useNavigate } from 'react-router-dom'
import { AppRoutes } from '../../helpers/routes'
import { validatePassword } from '../../helpers/utils'
import ToolTip, { Position } from '../../components/Tooltip'
import { useSnackbar } from 'notistack'
import RecoverPasswordService from '../../services/RecoverPasswordService'
import useRecoverPassword from '../../hooks/useRecoverPassword'

interface FormInterface {
    newPassword: string
    confirmedPassword: string
}

const DEFAULT_INFO: FormInterface = {
    newPassword: '',
    confirmedPassword: '',
}

interface PasswordRuleInterface {
    id: number
    rule: string
}

const PASSWORD_RULES: PasswordRuleInterface[] = [
    { id: 0, rule: 'Al menos una letra minúscula' },
    { id: 1, rule: 'Al menos una letra mayúscula' },
    { id: 2, rule: 'Al menos un número' },
    { id: 3, rule: 'Al menos 8 caracteres' },
    { id: 4, rule: 'No debe contener espacios' },
    { id: 5, rule: 'Las contraseñas deben coincidir' },
]

const Content = () => (
    <div className="flex flex-col px-4">
        <span className="flex w-[350px] text-base mt-2">
            La contraseña debe cumplir con los siguientes requerimientos:
        </span>
        <ul>
            {PASSWORD_RULES.map((ruleItem) => (
                <li
                    className="text-sm"
                    key={ruleItem.id}
                >
                    {ruleItem.rule}
                </li>
            ))}
        </ul>
    </div>
)

const NewPasswordPage = () => {
    const [info, setInfo] = useState<FormInterface>(DEFAULT_INFO)
    const [errors, setErrors] = useState<FormInterface>(DEFAULT_INFO)
    const [open, setOpen] = useState<boolean>(false)
    const [tooltipPosition, setTooltipPosition] = useState<Position>({})
    const navigate = useNavigate()
    const { enqueueSnackbar } = useSnackbar()
    const { email, code } = useRecoverPassword()

    const validateInfo = () => {
        const newErrors = {
            newPassword:
                info.newPassword === ''
                    ? 'Complete este campo.'
                    : validatePassword(info.newPassword)
                      ? ''
                      : 'La nueva contraseña no es válida.',
            confirmedPassword:
                info.confirmedPassword === ''
                    ? 'Complete este campo.'
                    : !validatePassword(info.confirmedPassword)
                      ? 'La contraseña a confirmar no es válida.'
                      : '',
        }

        const samePasswords = info.newPassword === info.confirmedPassword

        if (!samePasswords) {
            enqueueSnackbar('Las contraseñas deben coincidir', {
                variant: 'warning',
                autoHideDuration: 6000,
            })
        }

        setErrors(newErrors)

        return Object.values(newErrors).every((x) => x === '') && samePasswords
    }

    const handleConfirmPassword = async () => {
        if (!validateInfo()) return

        const response = await new RecoverPasswordService().updatePassword(
            email,
            code,
            info.newPassword,
        )
        if (response.status === 200) {
            navigate(AppRoutes.login)
        } else {
            enqueueSnackbar('Error inesperado', {
                variant: 'error',
                autoHideDuration: 6000,
            })
        }
    }

    const handleInput = (event: ChangeEvent<HTMLInputElement>) => {
        setInfo((prev) => ({
            ...prev,
            [event.target.name]: event.target.value,
        }))
    }

    const handleChangeOpen = () => {
        setOpen(!open)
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
                <span className="text-secondary text-xl">Recuperar Contraseña</span>
                <Divider />
                <div className="flex flex-col gap-6 mt-4">
                    <CustomInput
                        type="password"
                        label="Nueva Contraseña"
                        placeholder="Ingresa una nueva contraseña"
                        name="newPassword"
                        value={info.newPassword}
                        onChange={handleInput}
                        errorText={errors.newPassword}
                        error={errors.newPassword !== ''}
                        onMouseEnter={() => {
                            setTooltipPosition({ bottom: '15.5rem', right: '8rem' })
                            handleChangeOpen()
                        }}
                        onMouseLeave={handleChangeOpen}
                    />
                    <CustomInput
                        type="password"
                        label="Confirmar Contraseña"
                        placeholder="Confirma la nueva contraseña"
                        name="confirmedPassword"
                        value={info.confirmedPassword}
                        onChange={handleInput}
                        errorText={errors.confirmedPassword}
                        error={errors.confirmedPassword !== ''}
                        onMouseEnter={() => {
                            setTooltipPosition({ bottom: '10.5rem', right: '8rem' })
                            handleChangeOpen()
                        }}
                        onMouseLeave={handleChangeOpen}
                    />
                </div>
                <CustomButton
                    text="Ingresar"
                    className="w-full mt-4"
                    onClick={handleConfirmPassword}
                />
            </CustomPaper>
            <ToolTip
                open={open}
                position={tooltipPosition}
            >
                <Content />
            </ToolTip>
        </>
    )
}

export default NewPasswordPage
