const CustomPaper = ({ className, children }) => {
    return (
        <div className={`bg-white rounded-[20px] p-5 shadow -:w-full ${className}`}>{children}</div>
    )
}

export default CustomPaper
