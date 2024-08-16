import { useLocation, useNavigate } from 'react-router-dom'
import HomeIcon from '@mui/icons-material/Home'
import RedeemIcon from '@mui/icons-material/Redeem'
import BadgeIcon from '@mui/icons-material/Badge'
import NewspaperIcon from '@mui/icons-material/Newspaper'
import WorkIcon from '@mui/icons-material/Work'
import EmailIcon from '@mui/icons-material/Email'
import PeopleIcon from '@mui/icons-material/People'
import CustomButton from '../components/Button'
import AdminPanelSettingsIcon from '@mui/icons-material/AdminPanelSettings'
import BarChartIcon from '@mui/icons-material/BarChart'
import PendingActionsIcon from '@mui/icons-material/PendingActions'
import { isAdmin, isRootAdmin } from '../helpers/utils'

const userTabs = [
    {
        label: 'Home',
        route: '/home',
        icon: <HomeIcon />,
    },
    {
        label: 'Beneficios',
        route: '/benefits',
        icon: <RedeemIcon />,
    },
    {
        label: 'Credencial',
        route: '/credential',
        icon: <BadgeIcon />,
    },
    {
        label: 'Novedades',
        route: '/news',
        icon: <NewspaperIcon />,
    },
    {
        label: 'Bolsa de trabajo',
        route: '/jobs',
        icon: <WorkIcon />,
    },
    {
        label: 'Mensajes',
        route: '/messages',
        icon: <EmailIcon />,
    },
    {
        label: 'Comunidades',
        route: '/communities',
        icon: <PeopleIcon />,
    },
]

const adminTabs = [
    {
        label: 'Novedades',
        route: '/news',
        icon: <NewspaperIcon />,
    },
    {
        label: 'Publicaciones',
        route: '/posts',
        icon: <PendingActionsIcon />,
    },
    {
        label: 'Estadísticas',
        route: '/statistics',
        icon: <BarChartIcon />,
    },
]

const Sidebar = () => {
    const navigate = useNavigate()
    const { pathname } = useLocation()
    const hiddenAt = [
        'login',
        'register',
        'recover-password',
        'recovery-code',
        'new-password',
        'activateUser',
    ]

    const showSidebar = () => {
        return hiddenAt.every((path) => !pathname.includes(path))
    }

    const tabStyle = (route: string) =>
        pathname.split('/')[1] !== route.split('/')[1]
            ? 'bg-white text-primary'
            : 'bg-secondary text-white'

    const TabButton = ({ tab }: { tab: { label: string; route: string; icon: JSX.Element } }) => (
        <CustomButton
            key={tab.label}
            text={tab.label}
            onClick={() => navigate(tab.route)}
            className={`w-64 h-10 my-1 justify-start shadow-[2px_2px_2px_0px_rgba(38,_44,_71,_0.1)] ${tabStyle(tab.route)}`}
            startIcon={tab.icon}
        />
    )

    return (
        <div>
            {showSidebar() && (
                <aside className="sticky top-16 left-0 px-4 pt-8 pb-4 w-fit h-full bg-light shadow-[1px_0px_16px_0px_rgba(31,_34,_50,_0.25)] flex flex-col justify-between">
                    <div className="flex flex-col">
                        {isRootAdmin() && (
                            <TabButton
                                tab={{
                                    label: 'Administradores',
                                    route: '/admins',
                                    icon: <AdminPanelSettingsIcon />,
                                }}
                            />
                        )}
                        {isAdmin() ? (
                            <>
                                {adminTabs.map((tab) => (
                                    <TabButton tab={tab} />
                                ))}
                            </>
                        ) : (
                            <>
                                {userTabs.map((tab) => (
                                    <TabButton tab={tab} />
                                ))}
                            </>
                        )}
                    </div>
                </aside>
            )}
        </div>
    )
}

export default Sidebar
