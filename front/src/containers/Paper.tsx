import { ReactNode } from 'react'

type Props = {
    className?: string
    children: ReactNode
}
const CustomPaper = ({ className, children }: Props) => {
    return (
        <div className={`bg-white rounded-[20px] p-5 shadow box-border -:w-full ${className}`}>
            {children}
        </div>
    )
}

export default CustomPaper
