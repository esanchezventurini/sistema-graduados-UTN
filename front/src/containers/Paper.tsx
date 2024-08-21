import { ReactNode } from 'react'

type Props = {
    className?: string
    id?: string
    children: ReactNode
}
const CustomPaper = ({ className, id, children }: Props) => {
    return (
        <div
            id={id}
            className={`bg-white rounded-default shadow box-border -:p-5 -:w-full ${className}`}
        >
            {children}
        </div>
    )
}

export default CustomPaper
