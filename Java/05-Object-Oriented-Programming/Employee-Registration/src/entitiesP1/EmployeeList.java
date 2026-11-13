package entitiesP1;

public class EmployeeList {
	
	private Integer id;
	private String name;
	private double salary;
	
	
	public EmployeeList() {
		
	}
	
	public EmployeeList(Integer id, String name, Double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
		
	}
	
	public Integer getId() {
		return id;
		
	}
	
	public void setId(Integer id) {
		this.id = id;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public Double getSalary() {
		return salary;
		
	}
	
	public void setSalary(Double salary) {
		this.salary = salary;
		
	}
	
	public void increaseSalary(double percentage) {
		salary += salary * percentage / 100.0;
		
	}
	
	public String toString() {
		return id 
				+ ", "
				+ name 
				+ ", "
				+ String.format("%.2f", salary);
		
	}
	

}
