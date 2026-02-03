
public class Staff {
	private String ID;
	private String name;
	private double salary;
	
	public Staff(String ID,String name,double salary){
		this.ID = ID;
		this.name = name;
		this.salary = salary;
	}
	
	public String toString(){
		return ID + " | " + name + " | " + salary;
	}

	public String getID() {
		return ID;
	}

	public void setID(String iD) {
		ID = iD;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	
}
