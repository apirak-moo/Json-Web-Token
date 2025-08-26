import { createApp } from 'vue'
import './style.css'
import App from './App.vue'
import route from './route'
import './assets/font.css'

createApp(App)
    .use(route)
    .mount('#app')
