interface PasswordRuleInterface {
    id: number
    rule: string
}

const PASSWORD_RULES: PasswordRuleInterface[] = [
    { id: 0, rule: 'Al menos una letra minúscula' },
    { id: 1, rule: 'Al menos una letra mayúscula' },
    { id: 2, rule: 'Al menos un número' },
    { id: 3, rule: 'Al menos 8 caracteres' },
    { id: 4, rule: 'No debe contener espacios' },
    { id: 5, rule: 'Las contraseñas deben coincidir' },
]

const PasswordTooltip = () => (
    <div className="flex flex-col w-[350px] px-4">
        <span className="flex text-base mt-2">
            La contraseña debe cumplir con los siguientes requerimientos:
        </span>
        <ul>
            {PASSWORD_RULES.map((ruleItem) => (
                <li
                    className="text-sm"
                    key={ruleItem.id}
                >
                    {ruleItem.rule}
                </li>
            ))}
        </ul>
    </div>
)

export { PasswordTooltip }
