const config = {
  get() {
    return {
      url:
        process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
      name: process.env.VUE_APP_BASE_API,
    }
  },
  getProjectName() {
    return {
      projectName: `新能源充电桩管理微信小程序的设计与实现`,
    }
  },
}
export default config
