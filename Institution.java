public class Institution {
	int numOfStaff;
	Staff[] staffList;
	
	public Institution(int size){
		staffList = new Staff[size];
	}
	
	public void addStaff(Staff s){
		if(numOfStaff < staffList.length){
			staffList[numOfStaff++] = s;
		}
	}
	
	public int findStaff(String ID){
		for(int i = 0;i<numOfStaff; i++){
			if(staffList[i].getID().equals(ID)){
				return i;
			}
		}
		return -1;
	}
	
	public Staff getObj(int ind){
		return staffList[ind];
	}
}
