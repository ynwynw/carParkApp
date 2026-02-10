const dateUtils = require('../../utils/defautils')
const menuData=require('../../utils/menu.js')
const {
SendverificationCode,
option,
follow,wxbind,wxunbind
} = require('../../api/login.js')
const {
levelOption,
sheng,
update,
session
} = require('../../api/index.js')
const utils = require("../../utils/index.js")
Page({
data: {
code:'',
openid:'',
tableName:"",
    userInfo:'',
ro:{
},
username:'',
password:'',
role:'',
zhanghao:'',
mima:'',
touxiang:'../../static/upload.png',
tempPathtouxiang:'../../static/upload.png',
xingbieList:"男,女".split(','),
xingbieIndex:0,

xingming:'',

registerContainerClass: "",
role:wx.getStorageSync("nowTable")

},

async onLoad() {

wx.login({
provider: 'weixin',
success: function (res) {
let code = res.code;
if (code) {
this.setData({
code
});
}
}.bind(this)
});
let tableName = wx.getStorageSync("nowTable");
const  userInfo  = getApp().globalData.userInfo
    this.setData({
        tableName,
        userInfo
    })
const   baseURL= wx.getStorageSync('baseURL')+"/"
    let userInfoObj={}
    userInfoObj["username"]= userInfo.username==null?"":userInfo.username
    userInfoObj["password"]= userInfo.password==null?"":userInfo.password
    userInfoObj["role"]= userInfo.role==null?"":userInfo.role
    userInfoObj["zhanghao"]= userInfo.zhanghao==null?"":userInfo.zhanghao
    userInfoObj["mima"]= userInfo.mima==null?"":userInfo.mima
userInfo['touxiang']=userInfo?.touxiang?.replace('upload','file')
this.setData({
touxiang:baseURL+userInfo.touxiang,
tempPathtouxiang:baseURL+userInfo.touxiang,
})
    userInfoObj["xingbie"]= userInfo.xingbie==null?"":userInfo.xingbie
    userInfoObj["xingming"]= userInfo.xingming==null?"":userInfo.xingming
    userInfoObj['role']=wx.getStorageSync("nowTable");
    this.setData(
        userInfoObj
    )
//ss读取

},
async onShow() {
    this.getSession()
},
touxiangTap() {
wx.chooseImage({
count: 1,
sizeType: ['compressed'],
sourceType: ['album', 'camera'],
success: async (res) => {
const tempFilePaths = res.tempFilePaths;
// 本地临时图片的路径
this.setData({
tempPathtouxiang: tempFilePaths[0]
})
// 上传网络图片
const  baseURL=  wx.getStorageSync("baseURL")
wx.uploadFile({
url: `${baseURL}/file/upload`,
filePath: res.tempFilePaths[0],
name: 'file',
header: {
'Token': wx.getStorageSync('token')
},
success: (uploadFileRes) => {
let result = JSON.parse(uploadFileRes.data);
// result.file是上传成功为网络图片的名称
if (result.code == 0) {
this.setData({
        touxiang: 'file/' + result.file
})
} else {
wx.showToast({
    title: result.msg,
    icon: 'none',
    duration: 2000
});
}
}
})



}
})
},
xingbieChange(e) {
const selectedIndex = e.detail.value;
this.setData({
xingbieIndex: selectedIndex,
});
},
quitTap(){
let saveBaseURL = wx.getStorageSync('baseURL')

wx.clearStorageSync();
wx.setStorageSync('baseURL', saveBaseURL)
wx.reLaunch({
url: "/pages/login/login"
});
},
async  saveTap(){


const baseURL = wx.getStorageSync('baseURL') + "/"
const regex = new RegExp(baseURL, "g");
const resultObj={
username:this.data.username,
password:this.data.password,
password2:this.data.password2,
role:this.data.role,
zhanghao:this.data.zhanghao,
mima:this.data.mima,
mima2:this.data.mima2,
touxiang:this.data.touxiang.replace(regex, ""),
xingbie:this.data.xingbieIndex ? this.data.xingbieList[this.data.xingbieIndex] : "",
xingming:this.data.xingming,
id:getApp().globalData.userInfo.id

}
const role=wx.getStorageSync('nowTable')
const res = await update(role, resultObj)
if (res.code == 0) {
const userInfoRes = await session(role)
if (userInfoRes.code == 0) {
getApp().globalData.userInfo = userInfoRes.data
wx.reLaunch({
url: '/pages/center/center',
})
}
} else {
wx.showToast({
title: res.msg,
icon: "none"
})
}

},
async   getSession(){
let res = await session(this.data.role);
getApp().globalData.userInfo=res.data;
let obj={}
this.data.xingbieList.map((item,index)=>{
if(item==res.data.xingbie){
    obj["xingbieIndex"]=index;
}
})

this.setData({
openid:res.data.openid,
...obj
})
}
});