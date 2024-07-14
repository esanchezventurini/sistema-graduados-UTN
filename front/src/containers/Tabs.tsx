import TabContext from '@mui/lab/TabContext'
import TabList from '@mui/lab/TabList'
import TabPanel from '@mui/lab/TabPanel'
import Tab from '@mui/material/Tab'
import { ReactNode } from 'react'

type CustomTab = {
    value: string
    label: string
    content: ReactNode
}

type Props = {
    value: string
    tabs: Array<CustomTab>
    setValue: (value: string) => void
    className?: string
}
const CustomTabs = ({ className, setValue, tabs, value }: Props) => {
    const handleChange = (event: React.SyntheticEvent, newValue: string) => {
        setValue(newValue)
    }

    return (
        <div className={`-:w-full ${className}`}>
            <TabContext value={value}>
                <TabList
                    TabIndicatorProps={{
                        className: 'bg-primary',
                    }}
                    onChange={handleChange}
                    centered
                >
                    {tabs.map((tab) => (
                        <Tab
                            key={tab.value}
                            className="text-gray hover:text-secondary [&.Mui-selected]:text-secondary"
                            label={tab.label}
                            value={tab.value}
                            disableRipple
                        />
                    ))}
                </TabList>
                {tabs.map((tab) => (
                    <TabPanel
                        key={tab.value}
                        value={tab.value}
                    >
                        {tab.content}
                    </TabPanel>
                ))}
            </TabContext>
        </div>
    )
}

export default CustomTabs
