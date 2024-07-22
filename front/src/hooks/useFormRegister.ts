import { ChangeEvent, useState } from 'react'

export const DEFAULT_PERSONAL_INFO = {
    firstName: '',
    lastName: '',
    dni: '',
    birthdate: '',
    phone: '',
    residence: '',
    image: '',
}

export type TPersonalInfo = typeof DEFAULT_PERSONAL_INFO

export const DEFAULT_PROFESSIONAL_INFO: TProfessionalInfo = {
    id: '',
    companyName: '',
    job: '',
    startDate: '',
    endingDate: '',
    responsabilities: '',
    achievements: '',
}

export interface TProfessionalInfo {
    id: string
    companyName?: string
    job?: string
    startDate?: string
    endingDate?: string
    responsabilities?: string
    achievements?: string
}

export const DEFAULT_EDUCATIONAL_INFO: TEducationalInfo = {
    id: '',
    degree: '',
    school: '',
    carrer: '',
    startDate: '',
    endingDate: '',
    country: '',
}

export interface TEducationalInfo {
    id: string
    degree?: string
    school?: string
    carrer?: string
    startDate?: string
    endingDate?: string
    country?: string
}

const useFormRegister = () => {
    const [personalInfo, setPersonalInfo] = useState<TPersonalInfo>(DEFAULT_PERSONAL_INFO)
    const [professionalInfo, setProfessionalInfo] = useState<TProfessionalInfo[]>([])
    const [educationalInfo, setEducationalInfo] = useState<TEducationalInfo[]>([])

    const updatePersonalInfo = (event: ChangeEvent<HTMLInputElement>) => {
        setPersonalInfo((prev) => ({
            ...prev,
            [event.target.name]: event.target.value,
        }))
    }

    const savePersonalInfo = (info: TPersonalInfo) => {
        setPersonalInfo(info)
    }

    const saveInfo = (newInfo: TEducationalInfo | TProfessionalInfo, type: string, id?: string) => {
        const setInfo = type === 'work' ? setProfessionalInfo : setEducationalInfo

        if (id) {
            setInfo((prev: TEducationalInfo[] | TProfessionalInfo[]) =>
                prev.map((info) => (info.id === id ? newInfo : info)),
            )
        } else {
            setInfo((prev: TEducationalInfo[] | TProfessionalInfo[]) => [
                ...prev,
                {
                    ...newInfo,
                    id: (prev.length + 1).toString(),
                },
            ])
        }
    }

    const deleteInfo = (id: string, type: string) => {
        const [info, setInfo] =
            type === 'work'
                ? [professionalInfo, setProfessionalInfo]
                : [educationalInfo, setEducationalInfo]

        const updatedInfo = (info as Array<TEducationalInfo | TProfessionalInfo>)
            .filter((item) => item.id !== id)
            .map((item, index) => ({
                ...item,
                id: (index + 1).toString(),
            }))

        setInfo(updatedInfo)
    }

    return {
        personalInfo,
        professionalInfo,
        educationalInfo,
        updatePersonalInfo,
        savePersonalInfo,
        saveInfo,
        deleteInfo,
    }
}

export default useFormRegister
