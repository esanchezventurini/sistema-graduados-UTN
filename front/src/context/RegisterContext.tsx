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
    saveProfessionalInfo: () => {},
    saveEducationalInfo: () => {},
    deleteProfessionalInfo: () => {},
    deleteEducationalInfo: () => {},
} as {
    personalInfo: TPersonalInfo
    professionalInfo: TProfessionalInfo[]
    educationalInfo: TEducationalInfo[]
    updatePersonalInfo: (event: ChangeEvent<HTMLInputElement>) => void
    savePersonalInfo: (info: TPersonalInfo) => void
    saveProfessionalInfo: (info: TProfessionalInfo, index?: string) => void
    saveEducationalInfo: (info: TEducationalInfo, index?: string) => void
    deleteProfessionalInfo: (id: string) => void
    deleteEducationalInfo: (id: string) => void
})

const RegisterProvider = ({ children }: Props) => {
    const {
        personalInfo,
        professionalInfo,
        educationalInfo,
        updatePersonalInfo,
        savePersonalInfo,
        saveProfessionalInfo,
        saveEducationalInfo,
        deleteProfessionalInfo,
        deleteEducationalInfo,
    } = useFormRegister()

    const providerValues = useMemo(
        () => ({
            personalInfo,
            professionalInfo,
            educationalInfo,
            updatePersonalInfo,
            savePersonalInfo,
            saveProfessionalInfo,
            saveEducationalInfo,
            deleteProfessionalInfo,
            deleteEducationalInfo,
        }),
        [
            personalInfo,
            professionalInfo,
            educationalInfo,
            updatePersonalInfo,
            savePersonalInfo,
            saveProfessionalInfo,
            saveEducationalInfo,
            deleteProfessionalInfo,
            deleteEducationalInfo,
        ],
    )

    return <RegisterContext.Provider value={providerValues}>{children}</RegisterContext.Provider>
}

export default RegisterProvider
