import PhoneInput from 'react-phone-input-2'

interface Props {
    country?: string
    value: string
    onChange: (name: string, value: string) => void
}

const CustomPhoneInput = ({ country = 'ar', value, onChange }: Props) => {
    return (
        <PhoneInput
            country={country}
            value={value}
            onChange={(e) => onChange('phone', e)}
            inputStyle={{
                height: '55px',
                paddingLeft: '55px',
            }}
            buttonStyle={{
                height: '55px',
            }}
        />
    )
}

export default CustomPhoneInput
