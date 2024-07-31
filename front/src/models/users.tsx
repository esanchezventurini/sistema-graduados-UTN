export interface UserDTO {
    id: string
    firstName: string
    lastName: string
    picture: string
    email: string
    dni: String
    admin: boolean
    userLinkedinId: string
    dateOfBirth: Date
    phone: string
    nationality: string
    livesAbroad: boolean
    educationalHistories: [
        {
            degree: string
            school: string
            startDate: Date
            endDate: Date
            country: string
            areaOfStudy: string
        },
    ]
    workHistories: [
        {
            employerName: string
            jobTitle: string
            startDate: Date
            endDate: Date
            currentJob: boolean
            employerCountry: string
            description: string
        },
    ],
    validated: boolean
}
