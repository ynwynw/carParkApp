// pages/edit/edit.js

const {
detail,
option,
update,
add,
list,
follow,
faceMatch,
session,
rubbish,
levelOption,
baiduIdentify
} = require("../../api/index.js")

const des = require('../../utils/des.js')
const utils = require("../../utils/index.js")

Page({

/**
* 页面的初始数据
*/
data: {
imgIcon: "../../static/upload.png",
editStatus: false,
baseURL:'',
sessionReadArr:[],

detailList: null,
id: "",
cross:"",
ruleForm:{},
userid:getApp().globalData.userInfo.id,
userInfo:getApp().globalData.userInfo,
ro:{
},

chongdianzhanbianhao:"",
tupian:"",
xiaoshijiage:0,
shengyudianliang:"",
weizhi:"",
chongdianzhuangshuliang:"",
shebeileixing:"",
yuyuexiaoshi:0,
zhanghao:"",
sfsh:"",
  cheliangmingchengIndex: 0,
  cheliangmingchengList: [],
},


/**
* 生命周期函数--监听页面加载
*/
async onLoad(options) {
let userid
if (options?.id) {
this.setData({
editStatus: true
})

}
let nowTable = wx.getStorageSync("nowTable");
const res = await session(nowTable)
if(res.data.code==0){
getApp().globalData.userInfo=res?.data
userid = res?.data.id
this.setData({
userid
})

}
let baseURL =wx.getStorageSync('baseURL') + '/'
const id = getApp().globalData.detailId
this.setData({
refid:id,
baseURL
})
//人脸识别
const cheliangmingchengres = await option('cheliangxinxi/cheliangmingcheng')
cheliangmingchengres.data.unshift('请选择车辆名称')
this.setData({
cheliangmingchengList: cheliangmingchengres.data
})
let  ro=this.data.ro
if(options?.cross){
var obj = wx.getStorageSync('crossObj');
let refobjempty={}
for (var o in obj){
if(o=='chongdianzhanbianhao'){
    refobjempty["chongdianzhanbianhao"]=obj[o]
ro.chongdianzhanbianhao = true;
continue;
}else{
}

if(o=='tupian'){
 refobjempty['tupian']=obj[o];
 refobjempty['tupianPath']=baseURL+ obj[o].split(",")[0];
ro.tupian = true;
continue;
}else{
}

if(o=='xiaoshijiage'){
    refobjempty["xiaoshijiage"]=obj[o]
ro.xiaoshijiage = true;
continue;
}else{
}

if(o=='shengyudianliang'){
    refobjempty["shengyudianliang"]=obj[o]
ro.shengyudianliang = true;
continue;
}else{
}

if(o=='weizhi'){
    refobjempty["weizhi"]=obj[o]
ro.weizhi = true;
continue;
}else{
}

if(o=='chongdianzhuangshuliang'){
    refobjempty["chongdianzhuangshuliang"]=obj[o]
ro.chongdianzhuangshuliang = true;
continue;
}else{
}

if(o=='shebeileixing'){
    refobjempty["shebeileixing"]=obj[o]
ro.shebeileixing = true;
continue;
}else{
}

if(o=='yuyuexiaoshi'){
    refobjempty["yuyuexiaoshi"]=obj[o]
ro.yuyuexiaoshi = true;
continue;
}else{
}

if(o=='zhanghao'){
    refobjempty["zhanghao"]=obj[o]
ro.zhanghao = true;
continue;
}else{
}

if(o=='zongjia'){
    refobjempty["zongjia"]=obj[o]
ro.zongjia = true;
continue;
}else{
}

if(o=='cheliangmingcheng'){
    refobjempty["cheliangmingcheng"]=obj[o]
ro.cheliangmingcheng = true;
continue;
}else{
}

}

let  statusColumnName=wx.getStorageSync('statusColumnName');
statusColumnName=statusColumnName.replace('[',"").replace(']',"");
this.setData({
ro,
cross:options?.cross,
statusColumnName
})
this.setData(refobjempty)
}
if(id){
// 如果上一级页面传递了id，获取改id数据信息
const data=getApp().globalData.detailList;
let dataEmpty={};
cheliangmingchengres.data.map((item, index) => {
if (item == data.cheliangmingcheng) {
 this.setData({
cheliangmingchengIndex: index,
cheliangmingcheng: item
 })
}else if (this.data.cheliangmingchengList.length == 1) {
this.setData({
cheliangmingchengIndex: 0,
cheliangmingcheng: v
 })
}
})
for (var o in data){
if(o=='chongdianzhanbianhao') {
dataEmpty["chongdianzhanbianhao"] = data[o]
}
if(o=='tupian') {
dataEmpty['tupian'] = data[o];
dataEmpty['tupianPath'] = baseURL + data[o].split(",")[0];
}
if(o=='xiaoshijiage') {
dataEmpty["xiaoshijiage"] = data[o]
}
if(o=='shengyudianliang') {
dataEmpty["shengyudianliang"] = data[o]
}
if(o=='weizhi') {
dataEmpty["weizhi"] = data[o]
}
if(o=='chongdianzhuangshuliang') {
dataEmpty["chongdianzhuangshuliang"] = data[o]
}
if(o=='shebeileixing') {
dataEmpty["shebeileixing"] = data[o]
}
if(o=='yuyuexiaoshi') {
dataEmpty["yuyuexiaoshi"] = data[o]
}
if(o=='zhanghao') {
dataEmpty["zhanghao"] = data[o]
}
if(o=='zongjia') {
dataEmpty["zongjia"] = data[o]
}
if(o=='cheliangmingcheng') {
dataEmpty["cheliangmingcheng"] = data[o]
}
}
const url = wx.getStorageSync("baseURL") + "/"
const detailList = data
let  objtemp= {
detailList,
 tupian:data?.tupian?.split(',')[0],
 tupianPath:baseURL+data?.tupian?.split(',')[0],
}
this.setData(objtemp);

let h = this.data
let c = this.data
let d1 = this.data
let d2 = this.data
this.setData({
 zongjia: (c.xiaoshijiage*c.yuyuexiaoshi).toFixed(2),
});
this.setData(dataEmpty)
}else {
this.setData({
})
}
// ss读取
let sessionReadArr=[]
 if(!this.data.zhanghao&&getApp().globalData.userInfo.zhanghao){
 let zhanghao= getApp().globalData.userInfo.zhanghao
 ro.zhanghao=true
 this.setData({
   zhanghao,
  })
 sessionReadArr.push('zhanghao')
 }
this.setData({
cross:options?.cross,
ro,
id,
})

if (wx.getStorageSync('raffleType') ) {
 wx.removeStorageSync('raffleType')
 setTimeout(() => {
  this.submit()
 }, 300)
}














},
getUUID () {
return new Date().getTime();
},
onUnload: function () {
},
onShow() {
},
 commentScore(e){
 if(this.data?.commentScore){
  this.setData({
   commentScore:e.detail
  })
 }
 },


zongjiaTap() {
let h = this.data;
let c=this.data
let d2 = this.data

let a0 = c.xiaoshijiage*c.yuyuexiaoshi
const zongjia = a0.toFixed(2)
this.setData({
zongjia,
})

},





//cheliangmingcheng, 0
// 下拉变化
cheliangmingchengChange(e) {
this.setData({
 cheliangmingchengIndex:   e.detail.value,
 cheliangmingcheng :this.data.cheliangmingchengList[e.detail.value]
})
},






uploadtupian() {
wx.chooseImage({
count: 1,
sizeType: ['compressed'],
sourceType: ['album', 'camera'],
success: async (res) => {
const tempFilePaths = res.tempFilePaths;
// 本地临时图片的路径
this.setData({
 tupianPath: tempFilePaths[0]
})
let _this = this;
// 上传网络图片
const baseURL = wx.getStorageSync('baseURL')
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
    tupian: 'file/' + result.file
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

this.setData({
face: tempFilePaths[0]
});

}
})
},












































shhfInput(e){
this.setData({
shhf: e.detail.value // 每次输入变化时更新文本框的值
});},




shhfInput(e) {
this.setData({
shhf: e.detail.value // 每次输入变化时更新文本框的值
});
},






async submit() {
let that = this
var query = wx.createSelectorQuery();


const baseURL = wx.getStorageSync('baseURL') + "/"
const regex = new RegExp(baseURL, "g");
const obj={
chongdianzhanbianhao: this.data. chongdianzhanbianhao,
tupian:this.data.tupian?.replace(regex, ""),
xiaoshijiage: this.data. xiaoshijiage,
shengyudianliang: this.data. shengyudianliang,
weizhi: this.data. weizhi,
chongdianzhuangshuliang: this.data. chongdianzhuangshuliang,
shebeileixing: this.data. shebeileixing,
yuyuexiaoshi: this.data. yuyuexiaoshi,
zhanghao: this.data. zhanghao,
zongjia: this.data. zongjia,
ispay: this.data.ispay ? this.data.ispay : "未支付",
shhf:this.data.shhf,
cheliangmingcheng:this.data.cheliangmingcheng?this.data.cheliangmingcheng:'',
}
const detailId= getApp().globalData.detailId
const tableName= `yuyuexinxi`
//跨表计算判断
var obj2;
var  ruleForm=obj
obj2 = ruleForm
this.data.refid==""? ruleForm['refid']= getApp().globalData.detailId:""
ruleForm['userid']=getApp().globalData.userInfo.id;
var userInfo=getApp().globalData.userInfo
const sessionReadArr=this.data.sessionReadArr
const phonePattern = /^\(?\d{3}\)?[-.\s]?\d{3}[-.\s]?\d{4}$/;
const mobilePattern = /^(?:\+?86)?1[3-9]\d{9}$/;
const emailPattern = /^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$/;
const idPattern = /^[1-9]\d{5}(18|19|20)\d{2}(0[1-9]|1[0-2])(0[1-9]|[1-2]\d|3[0-1])\d{3}[\dxX]$/;
const urlPattern = /^(http|https):\/\/[\w\-]+(\.[\w\-]+)+[/#?]?.*$/;








 if(!this.data.xiaoshijiage ){
  wx.showToast({
   icon: "none",
   title: `小时价格不能为空`,
  })
  return
 }

const valuexiaoshijiage = this.data.xiaoshijiage;
if(isNaN(valuexiaoshijiage)  && this.data.xiaoshijiage){
wx.showToast({
icon: "none",
title: `小时价格应输入数字`,
})
return
}

if(this.data.xiaoshijiage==0){
wx.showToast({
icon: "none",
title: `小时价格不能为零`,
})
return
}










 if(!this.data.weizhi ){
  wx.showToast({
   icon: "none",
   title: `位置不能为空`,
  })
  return
 }













const valueyuyuexiaoshi = this.data.yuyuexiaoshi;
const isIntegeryuyuexiaoshi = /^[-+]?\d+$/.test(valueyuyuexiaoshi);
if(!isIntegeryuyuexiaoshi && this.data.yuyuexiaoshi){
wx.showToast({
icon: "none",
title: `预约小时应输入整数`,
})
return
}









const valuezongjia = this.data.zongjia;
if(isNaN(valuezongjia)  && this.data.zongjia){
wx.showToast({
icon: "none",
title: `总价应输入数字`,
})
return
}

if(this.data.zongjia==0){
wx.showToast({
icon: "none",
title: `总价不能为零`,
})
return
}






















//更新跨表属性
var crossuserid;
var crossrefid;
var crossoptnum;
if(this.data.cross) {
wx.setStorageSync('crossCleanType', true);
var statusColumnName = wx.getStorageSync('statusColumnName');
var statusColumnValue = wx.getStorageSync('statusColumnValue');
if (statusColumnName != '') {
obj2 = wx.getStorageSync('crossObj');
if (!statusColumnName.startsWith("[")) {
for (var o in obj2) {
if (statusColumnName==o){
obj2[o] = statusColumnValue;
}

}
var table = wx.getStorageSync('crossTable');

await update(table, obj2)
} else {

crossuserid =getApp().globalData.userInfo.id
crossrefid =  this.data.id
crossoptnum = wx.getStorageSync('statusColumnName');
crossoptnum = crossoptnum.replace(/\[/, "").replace(/\]/, "");
}
}
}
this.data.cross ? (crossrefid = obj2.id, crossuserid =getApp().globalData.userInfo.id) : ""
ruleForm?.crossrefid==undefined? ( ruleForm["crossrefid"] = obj2.id, ruleForm["crossuserid"] =getApp().globalData.userInfo.id ): "";
ruleForm?.shhf?ruleForm.shhf=this.data.shhf:''
if(crossrefid && crossuserid) {
ruleForm['crossuserid'] =getApp().globalData.userInfo.id;
ruleForm['crossrefid'] =obj2.id;
this.setData({
ruleForm
})
let params = {
page: 1,
limit: 10,
crossuserid: crossuserid,
crossrefid: crossrefid,
}
const tips = wx.getStorageSync('tips')
let corssRes = await list(`yuyuexinxi`, params)
crossoptnum = wx.getStorageSync('statusColumnName');
crossoptnum = crossoptnum.match(/\d+/g);
if (corssRes?.data?.total >= parseInt(crossoptnum)) {
wx.showToast({
icon: "none",
title: tips,
})
wx.removeStorageSync('crossCleanType');
return ;
}
else {
//跨表计算
if (ruleForm.id ) {
await update(`yuyuexinxi`, ruleForm)
}
else {
 this.data?.commentScore?ruleForm['score']= this.data.commentScore:'';
 await add(`yuyuexinxi`, ruleForm)
}
}
}
else {
//跨表计算
if (ruleForm.id || this.data.editStatus) {
this.data.editStatus?ruleForm['id']= getApp().globalData.detailId:""
await update(`yuyuexinxi`, ruleForm)
}
else {
 this.data?.commentScore?ruleForm['score']= this.data.commentScore:'';
await add(`yuyuexinxi`, ruleForm)
}
}
getApp().globalData.editorContent=''
wx.showToast({
title: '提交成功',
icon: "none"
})
const preId = getApp().globalData.detailId

if(table){
let res = await detail(table, preId)
if(res.code==0){
getApp().globalData.detailList = res.data
}

}
wx.navigateBack({
delta: 1,
complete: () => {
// 触发事件通知，传递需要更新的数据
const pages = getCurrentPages();
if (pages.length >= 1) {
const prePage = pages[pages.length - 1];
prePage.onLoad(); //
}
}
})

},
onHide() {

},


/**
* 生命周期函数--监听页面卸载
*/
onUnload() {

},


/**
* 页面相关事件处理函数--监听用户下拉动作
*/
onPullDownRefresh() {

},

/**
* 页面上拉触底事件的处理函数
*/
onReachBottom() {

},

/**
* 用户点击右上角分享
*/
onShareAppMessage() {

}
})