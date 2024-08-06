import { ReactNode } from 'react'

type Props = {
    className?: string
    children: ReactNode
}
const CustomPaper = ({ className, children }: Props) => {
    return (
        <div className={`bg-white rounded-default shadow box-border -:p-5 -:w-full ${className}`}>
            {children}
        </div>
    )
}

export default CustomPaper
