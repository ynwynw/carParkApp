	import {
		createRouter,
		createWebHashHistory
	} from 'vue-router'
	import news from '@/views/news/list'
	import tuikuanxinxi from '@/views/tuikuanxinxi/list'
	import yuyuexinxi from '@/views/yuyuexinxi/list'
    import menu_manage from '@/views/menu_manage/list'
	import quxiaoxinxi from '@/views/quxiaoxinxi/list'
	import users from '@/views/users/list'
	import shebeileixing from '@/views/shebeileixing/list'
	import discusschongdianzhanxinxi from '@/views/discusschongdianzhanxinxi/list'
	import chongdianxinxi from '@/views/chongdianxinxi/list'
	import yonghu from '@/views/yonghu/list'
	import chongdianzhanxinxi from '@/views/chongdianzhanxinxi/list'
	import cheliangxinxi from '@/views/cheliangxinxi/list'
	import wanchengxinxi from '@/views/wanchengxinxi/list'
	import config from '@/views/config/list'
	import usersCenter from '@/views/users/center'

export const routes = [{
		path: '/login',
		name: 'login',
		component: () => import('../views/login.vue')
	},{
		path: '/',
		name: '首页',
		component: () => import('../views/index'),
		children: [{
			path: '/',
			name: '首页',
			component: () => import('../views/HomeView.vue'),
			meta: {
				affix: true
			}
		}, {
			path: '/updatepassword',
			name: '修改密码',
			component: () => import('../views/updatepassword.vue')
		}
		
		,{
			path: '/usersCenter',
			name: '管理员个人中心',
			component: usersCenter
		}
		,{
			path: '/news',
			name: '新闻资讯',
			component: news
		}
		,{
			path: '/tuikuanxinxi',
			name: '退款信息',
			component: tuikuanxinxi
		}
		,{
			path: '/yuyuexinxi',
			name: '预约信息',
			component: yuyuexinxi
		}
        ,{
            path: '/menu',
            name: '菜单权限管理',
            component: menu_manage
        }
		,{
			path: '/quxiaoxinxi',
			name: '取消信息',
			component: quxiaoxinxi
		}
		,{
			path: '/users',
			name: '管理员',
			component: users
		}
		,{
			path: '/shebeileixing',
			name: '设备类型',
			component: shebeileixing
		}
		,{
			path: '/discusschongdianzhanxinxi',
			name: '充电站信息评论-评论',
			component: discusschongdianzhanxinxi
		}
		,{
			path: '/chongdianxinxi',
			name: '充电信息',
			component: chongdianxinxi
		}
		,{
			path: '/yonghu',
			name: '用户',
			component: yonghu
		}
		,{
			path: '/chongdianzhanxinxi',
			name: '充电站信息',
			component: chongdianzhanxinxi
		}
		,{
			path: '/cheliangxinxi',
			name: '车辆信息',
			component: cheliangxinxi
		}
		,{
			path: '/wanchengxinxi',
			name: '完成信息',
			component: wanchengxinxi
		}
		,{
			path: '/config',
			name: '轮播图',
			component: config
		}
		]
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router
