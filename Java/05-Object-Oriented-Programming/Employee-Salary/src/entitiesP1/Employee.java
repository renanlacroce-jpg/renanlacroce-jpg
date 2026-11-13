package entitiesP1;

public class Employee {
	
	public String name;
	public double grossSalary;
	public double tax;
	
	public double netSalary() {
		double tax1 = grossSalary - tax;
		return tax1;
	}
	
	public void IncreaseSalary(double isTax) {
		double tax2 = (grossSalary / 100) * isTax;
		grossSalary += tax2;
		
	}

}
