import { Document, Page, StyleSheet, Text, View } from '@react-pdf/renderer'
import { createTw } from 'react-pdf-tailwind'
import { Fragment } from 'react/jsx-runtime'
import { splitArrayIntoChunks } from '../../../helpers/utils'
import { PostgraduateDataType } from './PostgraduateStudies'

const color = '#CEDBED'

const tw = createTw({
    theme: {
        fontFamily: {
            sans: ['Comic Sans'],
        },
        extend: {
            colors: {
                custom: '#bada55',
            },
        },
    },
})

const rowStyle = StyleSheet.create({
    row: {
        flexDirection: 'row',
        borderBottomColor: color,
        borderBottomWidth: 1,
        alignItems: 'center',
        height: 24,
        fontStyle: 'bold',
    },
    name: {
        width: '25%',
        textAlign: 'left',
        borderRightColor: color,
        borderRightWidth: 1,
        paddingLeft: '8px',
    },
    email: {
        width: '35%',
        borderRightColor: color,
        borderRightWidth: 1,
        textAlign: 'left',
        paddingLeft: '8px',
    },
    area: {
        width: '25%',
        borderRightColor: color,
        borderRightWidth: 1,
        textAlign: 'left',
        paddingLeft: '8px',
    },
    school: {
        width: '15%',
        borderRightColor: color,
        borderRightWidth: 1,
        textAlign: 'left',
        paddingLeft: '8px',
    },
})

const TableRow = ({ data }: { data: PostgraduateDataType[] }) => {
    const rows = data.map((item) => (
        <View
            style={rowStyle.row}
            key={item.workingAbroadUser.email}
        >
            <Text style={rowStyle.name}>
                {item.workingAbroadUser.firstName + ' ' + item.workingAbroadUser.lastName}
            </Text>
            <Text style={rowStyle.email}>{item.workingAbroadUser.email}</Text>
            <Text style={rowStyle.area}>{item.educationalHistory.areaOfStudy}</Text>
            <Text style={rowStyle.school}>{item.educationalHistory.school}</Text>
        </View>
    ))
    return <Fragment>{rows}</Fragment>
}

const headerStyle = StyleSheet.create({
    container: {
        flexDirection: 'row',
        borderBottomColor: color,
        backgroundColor: color,
        borderBottomWidth: 1,
        alignItems: 'center',
        height: 24,
        textAlign: 'center',
        fontStyle: 'bold',
        flexGrow: 1,
    },
    name: {
        width: '25%',
        borderRightColor: color,
        borderRightWidth: 1,
    },
    email: {
        width: '35%',
        borderRightColor: color,
        borderRightWidth: 1,
    },
    area: {
        width: '25%',
        borderRightColor: color,
        borderRightWidth: 1,
    },
    school: {
        width: '15%',
        borderRightColor: color,
        borderRightWidth: 1,
    },
})

const TableHeader = () => (
    <View style={headerStyle.container}>
        <Text style={headerStyle.name}>Nombre</Text>
        <Text style={headerStyle.email}>Email</Text>
        <Text style={headerStyle.area}>Campo de estudio</Text>
        <Text style={headerStyle.school}>Institución</Text>
    </View>
)

const itemsStyle = StyleSheet.create({
    tableContainer: {
        flexDirection: 'row',
        flexWrap: 'wrap',
        borderWidth: 1,
        borderColor: color,
        marginTop: '-10px',
    },
})

const PDFTable = ({ data }: { data: PostgraduateDataType[] }) => (
    <View style={itemsStyle.tableContainer}>
        <TableHeader />
        <TableRow data={data} />
    </View>
)

const PostgraduateStudiesPDF = ({ data }: { data: PostgraduateDataType[] }) => {
    return (
        <Document>
            <Page size={'A4'}>
                <View style={tw('flex flex-col px-4 w-full text-sm')}>
                    <Text style={tw('text-3xl pt-5 text-[#333752] underline text-center')}>
                        Graduados con posgrados
                    </Text>
                    {splitArrayIntoChunks(data, 30).map((data, index) => (
                        <View
                            break={index > 0}
                            style={index > 0 ? tw('pt-12') : {}}
                        >
                            <PDFTable data={data} />
                        </View>
                    ))}
                </View>
            </Page>
        </Document>
    )
}

export default PostgraduateStudiesPDF
