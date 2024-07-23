import { useEffect } from 'react'
import CustomPaper from '../../containers/Paper'
import ExampleSelectObject from '../examples/ExampleSelects'
import ExampleTable from '../examples/ExampleTable'
import UserService from '../Services/UserService'
import React from 'react'

const userService = new UserService()

const HomePage = () => {
    useEffect(() => {
         userService.getCurrentUser()

         userService.pruebacsrf()
     }, [])

    return (
        <div className="flex flex-col gap-4 w-full pr-10">
            <CustomPaper>
                <div className="text-secondary font-bold text-3xl flex flex-col gap-4 text-center">
                    <span>Sistema de seguimiento de graduados</span>
                    <span className="text-primary">Home</span>
                </div>
                <ExampleTable />
                <ExampleSelectObject />
            </CustomPaper>
        </div>
    )
}

export default HomePage
