const {defineStore}=Pinia
/*
	state : 저장공간 => 출력에 필요한 데이터를 모아주는 곳(관리)
	       멤버변수 역할  / 전역변수
	
*/
const initialState=()=>({
	list:[],
	curpage:1,
	totalpage:0,
	startpage:0,
	endpage:0,
	count:0,
	no:0,
	detail:{},
	mList:[],
	iList:[]
})

const useRecipeStore=defineStore('recipe_list',{
	// 공유 변수
	state:initialState,
	// computed => 고정된 데이터, 계산 => 페이지
	getters:{ // 공통 사용 함수
		range:(state)=>{
			const arr=[]
			for(let i=state.startpage;i<=state.endpage; i++){
				arr.push(i)
			}
			return arr
		}
	},
	actions:{ // 데이터 가져오기(DB 연동)
		async recipeListData(){
			const res=await api.get('/recipe/list_vue',{
				params:{
					page:this.curpage
				}
			})
			console.log(res.data)
			this.setPageData(res.data)
		},
		setPageData(data){
			this.list=data.list
			this.curpage=data.pages[0]
			this.totalpage=data.pages[1]
			this.startpage=data.pages[2]
			this.endpage=data.pages[3]
			this.count=data.count
		},
		move(page){
			this.curpage=page
			this.recipeListData()
		},
		// 상세보기
		async recipeDetailData(){
			const res=await api.get('/recipe/detail_vue',{
				params:{
					no:this.no
				}
			})
			console.log(res.data)
			this.detail=res.data.vo
			this.mList=res.data.mList
			this.iList=res.data.iList
			//console.log(this.detail)
		}
	}
})