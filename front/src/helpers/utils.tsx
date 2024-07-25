import { Button } from '@mui/material'
import { SnackbarKey, useSnackbar } from 'notistack'

export const getEnumKeyByValue = (object: object, value: string | number) =>
    Object.keys(object).find((key) => object[key as keyof typeof object] === value)

export const dateFormatter = (input: Date) => {
    const inputDate = input.getUTCDate()
    const inputMonth = input.getUTCMonth() + 1

    const date = inputDate < 10 ? `0${inputDate}` : inputDate
    const month = inputMonth < 10 ? `0${inputMonth}` : inputMonth
    const year = input.getUTCFullYear()

    return `${date}/${month}/${year}`
}

export const validateEmail = (email: string) =>
    email
        .toLowerCase()
        .match(
            /^(([^<>()[\]\\.,;:\s@"]+(\.[^<>()[\]\\.,;:\s@"]+)*)|.(".+"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/,
        )

export function validateFormInfo<T extends Object>(info: T) {
    const fieldsNonEmpty = Object.entries(info).every(([key, value]) => {
        if (key === 'id' || key === 'endingDate') return true
        return value !== ''
    })

    return fieldsNonEmpty
}

export const validatePassword = (password: string) => {
    const regex: RegExp = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)[A-Za-z\d]{8,}$/
    const noSpaces = /^\S*$/

    return regex.test(password) && noSpaces.test(password)
}

export const CloseSnackbarButton = ({ key }: { key: SnackbarKey }) => {
    const { closeSnackbar } = useSnackbar()
    return (
        <Button
            onClick={() => closeSnackbar(key)}
            className="absolute left-0 top-0 w-full h-full"
        />
    )
}
