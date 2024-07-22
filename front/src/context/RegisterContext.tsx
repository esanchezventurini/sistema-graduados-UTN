import { ChangeEvent, createContext, ReactNode, useMemo } from 'react'
import useFormRegister, {
    DEFAULT_PERSONAL_INFO,
    TEducationalInfo,
    TPersonalInfo,
    TProfessionalInfo,
} from '../hooks/useFormRegister'

interface Props {
    children: ReactNode
}

export const RegisterContext = createContext({
    personalInfo: DEFAULT_PERSONAL_INFO,
    professionalInfo: [],
    educationalInfo: [],
    updatePersonalInfo: () => {},
    savePersonalInfo: () => {},
    saveInfo: () => {},
    deleteInfo: () => {},
} as {
    personalInfo: TPersonalInfo
    professionalInfo: TProfessionalInfo[]
    educationalInfo: TEducationalInfo[]
    updatePersonalInfo: (event: ChangeEvent<HTMLInputElement>) => void
    savePersonalInfo: (info: TPersonalInfo) => void
    saveInfo: (info: TProfessionalInfo | TEducationalInfo, type: string, index?: string) => void
    deleteInfo: (id: string, type: string) => void
})

const RegisterProvider = ({ children }: Props) => {
    const {
        personalInfo,
        professionalInfo,
        educationalInfo,
        updatePersonalInfo,
        savePersonalInfo,
        saveInfo,
        deleteInfo,
    } = useFormRegister()

    const providerValues = useMemo(
        () => ({
            personalInfo,
            professionalInfo,
            educationalInfo,
            updatePersonalInfo,
            savePersonalInfo,
            saveInfo,
            deleteInfo,
        }),
        [
            personalInfo,
            professionalInfo,
            educationalInfo,
            updatePersonalInfo,
            savePersonalInfo,
            saveInfo,
            deleteInfo,
        ],
    )

    return <RegisterContext.Provider value={providerValues}>{children}</RegisterContext.Provider>
}

export default RegisterProvider
