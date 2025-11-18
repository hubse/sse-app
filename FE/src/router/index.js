import { createRouter, createWebHistory } from 'vue-router';
import Home from '../pages/Home.vue';
import Process from '../pages/Process.vue';

const routes = [
  { path: '/', name: 'Home', component: Home },
  { path: '/process/:id', name: 'Process', component: Process, props: true }
];

const router = createRouter({
  history: createWebHistory(),
  routes
});

export default router;

