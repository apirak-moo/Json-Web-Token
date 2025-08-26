import { createRouter, createWebHistory } from "vue-router";
import Home from "@/pages/Home.vue";
import MainLayout from "@/layouts/MainLayout.vue";
import Login from "@/pages/Login.vue";
import Register from "@/pages/Register.vue";

const routes = [
    { 
        path: '/',
        component: MainLayout,
        children: [
            {
                path: '',
                component: Home,
            },
            {
                path: 'login',
                component: Login
            },
            {
                path: 'register',
                component: Register
            }
        ]
    }
]

export default createRouter({
    history: createWebHistory(),
    routes
})