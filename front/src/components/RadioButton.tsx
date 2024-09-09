import { FormControl, FormControlLabel, Radio, RadioGroup } from '@mui/material'
import { ChangeEvent } from 'react'

interface Props {
    label: string
    value: boolean
    name?: string
    onChange?: (event: ChangeEvent<HTMLInputElement>) => void
    className?: string
    disabled?: boolean
}
const CustomRadioButton = ({ label, value, onChange, name, className, disabled }: Props) => {
    return (
        <div className={`flex items-center gap-4 ${className}`}>
            <span>{label}</span>
            <div className="min-w-[130px]">
                <FormControl>
                    <RadioGroup
                        row
                        name={name}
                        value={value}
                        onChange={onChange}
                    >
                        <FormControlLabel
                            value={true}
                            control={<Radio className="text-primary" />}
                            label="Sí"
                            disabled={disabled}
                        />
                        <FormControlLabel
                            value={false}
                            control={<Radio className="text-primary" />}
                            label="No"
                            disabled={disabled}
                        />
                    </RadioGroup>
                </FormControl>
            </div>
        </div>
    )
}

export default CustomRadioButton
