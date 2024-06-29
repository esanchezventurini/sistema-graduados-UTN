export const GetEnumKeyByValue: (object: object, id: string | number) => string | undefined = (
    object,
    value,
) => Object.keys(object).find((key) => object[key as keyof typeof object] === value)

export const dateFormatter: (input: Date) => string = (input) => {
    const inputDate = input.getUTCDate()
    const inputMonth = input.getUTCMonth() + 1

    const date = inputDate < 10 ? `0${inputDate}` : inputDate
    const month = inputMonth < 10 ? `0${inputMonth}` : inputMonth
    const year = input.getUTCFullYear()

    return `${date}/${month}/${year}`
}
