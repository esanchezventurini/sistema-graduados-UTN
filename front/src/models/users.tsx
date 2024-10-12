export interface UserDTO {
    id: string
    firstName: string
    lastName: string
    picture: string
    email: string
    documentType: string
    documentValue: string
    admin: boolean
    userLinkedinId: string
    urlUserLinkedIn?: string
    dateOfBirth: string
    phone: string
    nationality: string
    livesAbroad: boolean
    educationalHistories: Array<UserEducationalHistoryDTO>
    workHistories: Array<UserWorkHistoryDTO>
    validated: boolean
    pendingApprove: boolean
}

export interface UserWorkHistoryDTO {
    employerName: string
    jobTitle: string
    startDate: Date
    endDate: Date
    currentJob: boolean
    employerCountry: string
    description: string
}

export interface UserEducationalHistoryDTO {
    degree: string
    school: string
    startDate: Date
    endDate: Date
    country: string
    areaOfStudy: string
}

export interface UserCredential {
    career: string
    dayOfGraduated: string
    documentType: string
    documentValue: string
    firstName: string
    image: string
    lastName: string
    qrCodeImage: string
    token: string
    university: string
}
