type Props = {
    title?: string
    subtitle?: string
}
const NoResults = ({
    title = 'No se encuentran resultados.',
    subtitle = 'Intente cambiar los parámetros de búsqueda.',
}: Props) => {
    return (
        <div className="flex">
            <img
                alt="No Results"
                src="/no-results.svg"
            />
            <div className="flex flex-col p-4 text-[#5A607F]">
                <span className="font-bold">{title}</span>
                <span className="font-medium">{subtitle}</span>
            </div>
        </div>
    )
}

export default NoResults
