import { ChangeEvent, useState } from 'react'

export const DEFAULT_PERSONAL_INFO = {
    firstName: '',
    lastName: '',
    dni: '',
    birthdate: '',
    phone: '',
    residence: '',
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

    const saveProfessionalInfo = (newInfo: TProfessionalInfo, id?: string) => {
        if (id) {
            setProfessionalInfo((prev) => prev.map((info) => (info.id === id ? newInfo : info)))
        } else {
            const newId = (professionalInfo.length + 1).toString()
            setProfessionalInfo((prev) => [
                ...prev,
                {
                    ...newInfo,
                    id: newId,
                },
            ])
        }
    }

    const deleteProfessionalInfo = (id: string) => {
        const updatedInfo = professionalInfo
            .filter((info) => info.id !== id)
            .map((info, index) => ({
                ...info,
                id: (index + 1).toString(),
            }))

        setProfessionalInfo(updatedInfo)
    }

    const saveEducationalInfo = (newInfo: TEducationalInfo, id?: string) => {
        if (id) {
            setEducationalInfo((prev) => prev.map((info) => (info.id === id ? newInfo : info)))
        } else {
            const newId = (educationalInfo.length + 1).toString()
            setEducationalInfo((prev) => [
                ...prev,
                {
                    ...newInfo,
                    id: newId,
                },
            ])
        }
    }

    const deleteEducationalInfo = (id: string) => {
        const updatedInfo = educationalInfo
            .filter((info) => info.id !== id)
            .map((info, index) => ({
                ...info,
                id: (index + 1).toString(),
            }))

        setEducationalInfo(updatedInfo)
    }

    return {
        personalInfo,
        professionalInfo,
        educationalInfo,
        updatePersonalInfo,
        savePersonalInfo,
        saveProfessionalInfo,
        saveEducationalInfo,
        deleteProfessionalInfo,
        deleteEducationalInfo,
    }
}

export default useFormRegister
