import Slider, { SliderProps } from '@mui/material/Slider'

interface Props extends SliderProps {
    labels?: (number: number) => number | string | JSX.Element
    cleanLabel?: boolean
    className?: string
}

const CustomSlider = ({ className, labels, cleanLabel = false, ...restOfProps }: Props) => (
    <Slider
        className={`${className}`}
        slotProps={{
            valueLabel: {
                className: cleanLabel
                    ? 'bg-transparent text-primary font-normal bottom-[4px]'
                    : 'bg-primary bottom-[4px]',
            },
        }}
        valueLabelFormat={labels}
        {...restOfProps}
    />
)

export default CustomSlider
