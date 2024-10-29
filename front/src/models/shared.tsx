export interface FetchResponse {
    ok: boolean
    status: number
    statusText: string
    data: any
    errorCode?: number
}

export interface AppConfig {
    university: string
    email: string
    careers: string[]
    logo: string
}
