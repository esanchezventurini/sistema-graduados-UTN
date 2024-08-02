import { ChangeEvent, useState } from 'react'
import CustomPaper from '../../containers/Paper'
import { Divider } from '@mui/material'
import CustomInput from '../../components/TextInput'
import CustomButton from '../../components/Button'
import { useNavigate } from 'react-router-dom'
import { AppRoutes } from '../../helpers/routes'
import { validatePassword } from '../../helpers/utils'
import { useSnackbar } from 'notistack'
import RecoverPasswordService from '../../services/RecoverPasswordService'
import useRecoverPassword from '../../hooks/useRecoverPassword'
import { Tooltip } from 'react-tooltip'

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
    <div className="flex flex-col w-[350px] px-4">
        <span className="flex text-base mt-2">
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

const NewPassword = () => {
    const [info, setInfo] = useState<FormInterface>(DEFAULT_INFO)
    const [errors, setErrors] = useState<FormInterface>(DEFAULT_INFO)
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
                        className="tooltip"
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
                        className="tooltip"
                    />
                </div>
                <CustomButton
                    text="Confirmar"
                    className="w-full mt-4"
                    onClick={handleConfirmPassword}
                />
            </CustomPaper>
            <Tooltip
                anchorSelect=".tooltip"
                place="right"
                className="shadow-custom bg-secondary text-white rounded-md w-[300px]"
            >
                <Content />
            </Tooltip>
        </>
    )
}

export default NewPassword
