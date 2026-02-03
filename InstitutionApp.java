
public class InstitutionApp {
	public static void main(String[] args){
		Institution ins = new Institution(1000);
		
		Staff s1 = new Staff("1","Ahmad",15400);
		Staff s2 = new Staff("2","Ali",10600);
		Staff s3 = new Staff("3","Ahmad",17000);
		ins.addStaff(s1);
		ins.addStaff(s2);
		ins.addStaff(s3);
		
		System.out.println(ins.getObj(ins.findStaff("2")));

		
	}
}
