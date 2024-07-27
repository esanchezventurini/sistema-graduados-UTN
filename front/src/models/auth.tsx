import { formatDateStringToLocalDate } from '../helpers/utils'
import { TEducationalInfo, TProfessionalInfo, TRegisterFullInfo } from '../hooks/useFormRegister'

class ProfessionalInfoDTO {
    employerName: string
    jobTitle: string
    startDate: string
    endDate?: string
    currentJob: boolean
    employerCountry: string
    description: string

    constructor(info: TProfessionalInfo) {
        this.employerName = info.companyName!
        this.jobTitle = info.job!
        this.startDate = formatDateStringToLocalDate(info.startDate!)
        this.endDate = info.endingDate ? formatDateStringToLocalDate(info.endingDate) : undefined
        this.currentJob = info.endingDate === ''
        this.employerCountry = info.country!
        this.description = info.responsabilities!
    }
}

class EducationalInfoDTO {
    degree: string
    school: string
    startDate: string
    endDate?: string
    country: string
    areaOfStudy: string

    constructor(info: TEducationalInfo) {
        this.degree = info.degree!
        this.school = info.school!
        this.startDate = formatDateStringToLocalDate(info.startDate!)
        this.endDate = info.endingDate ? formatDateStringToLocalDate(info.endingDate) : undefined
        this.country = info.country!
        this.areaOfStudy = info.carrer!
    }
}

export class RegisterInfoDTO {
    firstName: string
    lastName: string
    email: string
    password: string
    dni: string
    dateOfBirth: string
    phone: string
    region: string
    educationalHistories: Array<EducationalInfoDTO>
    workHistories: Array<ProfessionalInfoDTO>

    constructor(info: TRegisterFullInfo) {
        this.firstName = info.personalInfo.firstName
        this.lastName = info.personalInfo.lastName
        this.email = info.registerInfo.email
        this.password = info.registerInfo.password
        this.dni = info.personalInfo.dni
        this.dateOfBirth = formatDateStringToLocalDate(info.personalInfo.birthdate)
        this.phone = info.personalInfo.phone
        this.region = info.personalInfo.residence
        this.educationalHistories = info.educationalInfo.map((item) => new EducationalInfoDTO(item))
        this.workHistories = info.professionalInfo.map((item) => new ProfessionalInfoDTO(item))
    }
}