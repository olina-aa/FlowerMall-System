import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import MerchantLogistics from '@/views/Logistics.vue'
import AdminLogistics from '@/views/AdminLogistics.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: HomeView,
    },
    {
      path: '/merchant/logistics',
      name: 'MerchantLogistics',
      component: MerchantLogistics
    },
    {
      path: '/logistics/admin',
      name: 'AdminLogistics',
      component: AdminLogistics
    },
    {
      path: '/about',
      name: 'about',
      // route level code-splitting
      // this generates a separate chunk (About.[hash].js) for this route
      // which is lazy-loaded when the route is visited.
      component: () => import('../views/AboutView.vue'),
    },
  ],
})

export default router
