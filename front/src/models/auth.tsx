import { TRegisterFullInfo } from '../hooks/useFormRegister'

export class RegisterInfoDTO {
    firstName: string
    lastName: string
    email: string
    //  ...

    constructor(info: TRegisterFullInfo) {
        this.firstName = info.personalInfo.firstName
        this.lastName = info.personalInfo.lastName
        this.email = info.registerInfo.email
    }
}
