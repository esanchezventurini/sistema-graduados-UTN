import { ReactNode } from 'react'

export interface Position {
    top?: string
    left?: string
    bottom?: string
    right?: string
}

export interface ToolTipProps {
    open: boolean
    position: Position
    children: ReactNode
}

const ToolTip = ({ open, position, children }: ToolTipProps) => {
    return (
        <>
            {open && (
                <div
                    className="flex items-center absolute"
                    style={{
                        top: position.top,
                        left: position.left,
                        bottom: position.bottom,
                        right: position.right,
                    }}
                >
                    <img
                        src="/tooltip-arrow.svg"
                        alt=""
                        className="w-[8px] h-[16px]"
                        style={{
                            filter: 'brightness(0) saturate(100%) invert(19%) sepia(25%) saturate(799%) hue-rotate(193deg) brightness(98%) contrast(91%)',
                        }}
                    />
                    <div className="shadow-custom bg-secondary text-white rounded-md">
                        {children}
                    </div>
                </div>
            )}
        </>
    )
}

export default ToolTip
