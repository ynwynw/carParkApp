<template>
	<div>
		<el-dialog modal-class="edit_form_modal" class="edit_form" v-model="formVisible" :title="formTitle" width="50%" destroy-on-close :fullscreen='false'>
			<el-form class="formModel_form" ref="formRef" :model="form" :rules="rules">
				<el-row >
					<el-col :span="24">
						<el-form-item label="充电站编号" prop="chongdianzhanbianhao">
							<el-input class="list_inp" v-model="form.chongdianzhanbianhao" placeholder="充电站编号"
                                type="text"
								:readonly="!isAdd||disabledForm.chongdianzhanbianhao?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item prop="tupian"
									  label="图片"
						>
							<uploads
								:disabled="!isAdd||disabledForm.tupian?true:false"
								action="file/upload"
								tip="请上传图片"
								style="width: 100%;text-align: left;"
								:fileUrls="form.tupian?form.tupian:''" 
								@change="tupianUploadSuccess">
							</uploads>
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="小时价格" prop="xiaoshijiage">
							<el-input class="list_inp" v-model.number="form.xiaoshijiage" placeholder="小时价格"
                                type="number"
								:readonly="!isAdd||disabledForm.xiaoshijiage?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="剩余电量" prop="shengyudianliang">
							<el-input class="list_inp" v-model="form.shengyudianliang" placeholder="剩余电量"
                                type="text"
								:readonly="!isAdd||disabledForm.shengyudianliang?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="位置" prop="weizhi">
							<el-input class="list_inp" v-model="form.weizhi" placeholder="位置"
                                type="text"
								:readonly="!isAdd||disabledForm.weizhi?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="充电桩数量" prop="chongdianzhuangshuliang">
							<el-input class="list_inp" v-model="form.chongdianzhuangshuliang" placeholder="充电桩数量"
                                type="text"
								:readonly="!isAdd||disabledForm.chongdianzhuangshuliang?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="设备类型" prop="shebeileixing">
							<el-input class="list_inp" v-model="form.shebeileixing" placeholder="设备类型"
                                type="text"
								:readonly="!isAdd||disabledForm.shebeileixing?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="预约小时" prop="yuyuexiaoshi">
							<el-input class="list_inp" v-model.number="form.yuyuexiaoshi" placeholder="预约小时"
                                type="text"
								:readonly="!isAdd||disabledForm.yuyuexiaoshi?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="账号" prop="zhanghao">
							<el-input class="list_inp" v-model="form.zhanghao" placeholder="账号"
                                type="text"
								:readonly="!isAdd||disabledForm.zhanghao?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="总价" prop="zongjia">
							<el-input class="list_inp" v-model="zongjia" :readonly="true" placeholder="总价" />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="车辆名称" prop="cheliangmingcheng">
							<el-select
								class="list_sel"
								:disabled="!isAdd||disabledForm.cheliangmingcheng?true:false"
								v-model="form.cheliangmingcheng" 
								placeholder="请选择车辆名称"
								>
								<el-option v-for="(item,index) in cheliangmingchengLists" :label="item"
									:value="item"
									>
								</el-option>
							</el-select>
						</el-form-item>
					</el-col>
				</el-row>
			</el-form>
			<template #footer v-if="isAdd||type=='logistics'||type=='reply'">
				<span class="formModel_btn_box">
					<el-button class="cancel_btn" @click="closeClick">取消</el-button>
					<el-button class="confirm_btn" type="primary" @click="save"
						>
						提交
					</el-button>
				</span>
			</template>
		</el-dialog>
	</div>
</template>
<script setup>
	import {
		reactive,
		ref,
		getCurrentInstance,
		nextTick,
		computed,
		defineEmits
	} from 'vue'
    import {
        useStore
    } from 'vuex';
    const store = useStore()
    const user = computed(()=>store.getters['user/session'])
	const context = getCurrentInstance()?.appContext.config.globalProperties;	
	const emit = defineEmits(['formModelChange'])
	//基础信息
	const tableName = 'yuyuexinxi'
	const formName = '预约信息'
	//基础信息
	//form表单
	const form = ref({})
	const disabledForm = ref({
        chongdianzhanbianhao : false,
        tupian : false,
        xiaoshijiage : false,
        shengyudianliang : false,
        weizhi : false,
        chongdianzhuangshuliang : false,
        shebeileixing : false,
        yuyuexiaoshi : false,
        zhanghao : false,
        zongjia : false,
        ispay : false,
        sfsh : false,
        shhf : false,
        cheliangmingcheng : false,
	})
	const formVisible = ref(false)
	const isAdd = ref(false)
	const formTitle = ref('')
    
	const rules = ref({
		chongdianzhanbianhao: [
		],
		tupian: [
		],
		xiaoshijiage: [
			{required: true,message: '请输入',trigger: 'blur'}, 
			{ validator: context.$toolUtil.validator.number, trigger: 'blur' },
		],
		shengyudianliang: [
		],
		weizhi: [
			{required: true,message: '请输入',trigger: 'blur'}, 
		],
		chongdianzhuangshuliang: [
		],
		shebeileixing: [
		],
		yuyuexiaoshi: [
			{ validator: context.$toolUtil.validator.intNumber, trigger: 'blur' },
		],
		zhanghao: [
		],
		zongjia: [
			{ validator: context.$toolUtil.validator.number, trigger: 'blur' },
		],
		ispay: [
		],
		sfsh: [
		],
		shhf: [
		],
		cheliangmingcheng: [
		],
	})
	//表单验证
	
	const formRef = ref(null)
	const id = ref(0)
	const type = ref('')
	//图片上传回调
	const tupianUploadSuccess=(e)=>{
		form.value.tupian = e
	}
	//车辆名称列表
	const cheliangmingchengLists = ref([])
	const zongjia =computed(()=>{
		let c = form.value
        let a = Number(c.xiaoshijiage)*Number(c.yuyuexiaoshi)
        form.value.zongjia = Number(a)?Number(parseFloat(a).toFixed(2)) : 0
        return Number(a)?Number(parseFloat(a).toFixed(2)) : 0
	})

	//获取唯一标识
	const getUUID =()=> {
      return new Date().getTime();
    }
	//重置
	const resetForm = () => {
		form.value = {
			chongdianzhanbianhao: '',
			tupian: '',
			xiaoshijiage: '',
			shengyudianliang: '',
			weizhi: '',
			chongdianzhuangshuliang: '',
			shebeileixing: '',
			yuyuexiaoshi: '',
			zhanghao: '',
			zongjia: '',
			shhf: '',
			cheliangmingcheng: '',
		}
	}
	//获取info
	const getInfo = ()=>{
		context?.$http({
			url: `${tableName}/info/${id.value}`,
			method: 'get'
		}).then(res => {
			let reg=new RegExp('../../../file','g')
			form.value = res.data.data
			formVisible.value = true
		})
	}
	const crossRow = ref('')
	const crossTable = ref('')
	const crossTips = ref('')
	const crossColumnName = ref('')
	const crossColumnValue = ref('')
	//初始化
	const init=(formId=null,formType='add',formNames='',row=null,table=null,statusColumnName=null,tips=null,statusColumnValue=null)=>{
		resetForm()
		if(formId){
			id.value = formId
			type.value = formType
		}
		if(formType == 'add'){
			isAdd.value = true
			formTitle.value = '新增' + formName
			formVisible.value = true
		}else if(formType == 'info'){
			isAdd.value = false
			formTitle.value = '查看' + formName
			getInfo()
		}else if(formType == 'edit'){
			isAdd.value = true
			formTitle.value = '修改' + formName
			getInfo()
		}
		else if(formType == 'cross'){
			isAdd.value = true
			formTitle.value = formNames
			// getInfo()
			for(let x in row){
				if(x=='chongdianzhanbianhao'){
					form.value.chongdianzhanbianhao = row[x];
					disabledForm.value.chongdianzhanbianhao = true;
					continue;
				}
				if(x=='tupian'){
					form.value.tupian = row[x];
					disabledForm.value.tupian = true;
					continue;
				}
				if(x=='xiaoshijiage'){
					form.value.xiaoshijiage = row[x];
					disabledForm.value.xiaoshijiage = true;
					continue;
				}
				if(x=='shengyudianliang'){
					form.value.shengyudianliang = row[x];
					disabledForm.value.shengyudianliang = true;
					continue;
				}
				if(x=='weizhi'){
					form.value.weizhi = row[x];
					disabledForm.value.weizhi = true;
					continue;
				}
				if(x=='chongdianzhuangshuliang'){
					form.value.chongdianzhuangshuliang = row[x];
					disabledForm.value.chongdianzhuangshuliang = true;
					continue;
				}
				if(x=='shebeileixing'){
					form.value.shebeileixing = row[x];
					disabledForm.value.shebeileixing = true;
					continue;
				}
				if(x=='yuyuexiaoshi'){
					form.value.yuyuexiaoshi = row[x];
					disabledForm.value.yuyuexiaoshi = true;
					continue;
				}
				if(x=='zhanghao'){
					form.value.zhanghao = row[x];
					disabledForm.value.zhanghao = true;
					continue;
				}
				if(x=='zongjia'){
					form.value.zongjia = row[x];
					disabledForm.value.zongjia = true;
					continue;
				}
				if(x=='cheliangmingcheng'){
					form.value.cheliangmingcheng = row[x];
					disabledForm.value.cheliangmingcheng = true;
					continue;
				}
			}
			if(row){
				crossRow.value = row
			}
			if(table){
				crossTable.value = table
			}
			if(tips){
				crossTips.value = tips
			}
			if(statusColumnName){
				crossColumnName.value = statusColumnName
			}
			if(statusColumnValue){
				crossColumnValue.value = statusColumnValue
			}
			formVisible.value = true
		}

		context?.$http({
			url: `${context?.$toolUtil.storageGet('sessionTable')}/session`,
			method: 'get'
		}).then(res => {
			var json = res.data.data
			if(json.hasOwnProperty('zhanghao')&& context?.$toolUtil.storageGet("role")!="管理员"){
				form.value.zhanghao = json.zhanghao
				disabledForm.value.zhanghao = true;
			}
		})
		context?.$http({
			url: `option/cheliangxinxi/cheliangmingcheng`,
			method: 'get'
		}).then(res=>{
			cheliangmingchengLists.value = res.data.data
		})
	}
	//初始化
	//声明父级调用
	defineExpose({
		init
	})
	//关闭
	const closeClick = () => {
		formVisible.value = false
	}
	//富文本
	const editorChange = (e,name) =>{
		form.value[name] = e
	}
	//提交
	const save= async ()=>{
		if(form.value.tupian!=null) {
			form.value.tupian = form.value.tupian.replace(new RegExp(context?.$config.url,"g"),"");
		}
		var table = crossTable.value
		var objcross = JSON.parse(JSON.stringify(crossRow.value))
		let crossUserId = ''
		let crossRefId = ''
		let crossOptNum = ''
		if(type.value == 'cross'){
			if(crossColumnName.value!=''){
				if(!crossColumnName.value.startsWith('[')){
					for(let o in objcross){
						if(o == crossColumnName.value){
							objcross[o] = crossColumnValue.value
						}
					}
					//修改跨表数据
					changeCrossData(objcross)
				}else{
					crossUserId = user.value.id
					crossRefId = objcross['id']
					crossOptNum = crossColumnName.value.replace(/\[/,"").replace(/\]/,"")
				}
			}
		}
		formRef.value.validate((valid)=>{
			if(valid){
				if(crossUserId&&crossRefId){
					form.value.crossuserid = crossUserId
					form.value.crossrefid = crossRefId
					let params = {
						page: 1,
						limit: 1000, 
						crossuserid:form.value.crossuserid,
						crossrefid:form.value.crossrefid,
					}
					context?.$http({
						url: `${tableName}/page`,
						method: 'get', 
						params: params 
					}).then(res=>{
						if(res.data.data.total>=crossOptNum){
							context?.$toolUtil.message(`${crossTips.value}`,'error')
							return false
						}else{
							context?.$http({
								url: `${tableName}/${!form.value.id ? "save" : "update"}`,
								method: 'post', 
								data: form.value 
							}).then(async res=>{
								emit('formModelChange')
								context?.$toolUtil.message(`操作成功`,'success')
                                formVisible.value = false
							})
						}
					})
				}else{
					context?.$http({
						url: `${tableName}/${!form.value.id ? "save" : "update"}`,
						method: 'post', 
						data: form.value 
					}).then(async (res)=>{
						emit('formModelChange')
						context?.$toolUtil.message(`操作成功`,'success')
                        formVisible.value = false
					})
				}
			}else{
                context.$message.error('请完善信息')
            }
		})
	}
	//修改跨表数据
	const changeCrossData = async (row)=>{
        if(type.value == 'cross'){
            await context?.$http({
                url: `${crossTable.value}/update`,
                method: 'post',
                data: row
            }).then(res=>{})
        }
	}
</script>
<style lang="scss" scoped>
	// 表单
	.formModel_form{
		// form item
		:deep(.el-form-item) {
			//label
			.el-form-item__label {
			}
			// 内容盒子
			.el-form-item__content {
				// 输入框
				.list_inp {
				}
				// 下拉框
				.list_sel {
					//去掉默认样式
					.select-trigger{
						height: 100%;
						.el-input{
							height: 100%;
						}
					}
				}
				//图片上传样式
				.el-upload-list  {
					//提示语
					.el-upload__tip {
					}
					//外部盒子
					.el-upload--picture-card {
						//图标
						.el-icon{
						}
					}
					.el-upload-list__item {
					}
				}
			}
		}
	}
	// 按钮盒子
	.formModel_btn_box {
		.cancel_btn {
		}
		.cancel_btn:hover {
		}
		
		.confirm_btn {
		}
		.confirm_btn:hover {
		}
	}
</style>
