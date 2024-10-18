import ArrowBackIcon from '@mui/icons-material/ArrowBack'
import CustomIconButton from './IconButton'

const GoBackButton = ({ navigate }: { navigate: () => void }) => {
    return (
        <CustomIconButton
            className="bg-white text-secondary rounded-[5px] shadow hover:bg-primary hover:text-white"
            icon={<ArrowBackIcon />}
            onClick={navigate}
        />
    )
}

export default GoBackButton
