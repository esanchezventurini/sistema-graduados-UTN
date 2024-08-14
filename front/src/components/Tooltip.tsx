import { LikeDTO } from '../models/post'

interface PasswordRuleInterface {
    id: number
    rule: string
}

const PASSWORD_RULES: PasswordRuleInterface[] = [
    { id: 0, rule: 'Al menos una letra minúscula' },
    { id: 1, rule: 'Al menos una letra mayúscula' },
    { id: 2, rule: 'Al menos un número' },
    { id: 3, rule: 'Al menos un caracter especial (!@#$%^&*)' },
    { id: 4, rule: 'Al menos 8 caracteres' },
    { id: 5, rule: 'No debe contener espacios' },
    { id: 6, rule: 'Las contraseñas deben coincidir' },
]

const PasswordTooltip = () => (
    <div className="flex flex-col">
        <span className="flex text-base mt-2">
            La contraseña debe cumplir con los siguientes requerimientos:
        </span>
        <ul>
            {PASSWORD_RULES.map((ruleItem) => (
                <li
                    className="text-s w-[250px]"
                    key={ruleItem.id}
                >
                    {ruleItem.rule}
                </li>
            ))}
        </ul>
    </div>
)

interface LikesTooltipProps {
    likes: LikeDTO[]
}

const LikesTooltip = ({ likes }: LikesTooltipProps) => {
    return (
        <>
            {likes.length > 0 && (
                <div className="flex flex-col px-4">
                    {likes.slice(0, 5).map((like) => (
                        <span key={like.user.email}>
                            {like.user.firstName + ' ' + like.user.lastName}
                        </span>
                    ))}
                </div>
            )}
            {likes.length > 5 && (
                <div className="flex flex-col px-4">{`${likes.length - 5} más`}</div>
            )}
        </>
    )
}

export { PasswordTooltip, LikesTooltip }
