export const AppRoutes = {
    root: '/',
    home: '/home',
    login: '/login',
    register: {
        page: '/register',
        form: '/register/user',
        workForm: (id: string) => `/register/work/${id}`,
        workFormEmpty: '/register/work',
        educationForm: (id: string) => `/register/education/${id}`,
        educationFormEmpty: '/register/education',
    },
}

export const ApiRoutes = {
    exampleController: {
        exampleEndpoint: '/exampleController/exampleEndpoint',
    },
}
