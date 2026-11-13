package entitiesP1;

public class StudentsGrade {
	
	public String name;
	public double fGrade;
	public double sGrade;
	public double tGrade;
	
	public double FinalGrade() {
			double sum = fGrade + sGrade + tGrade;
			return sum;
			
		}
		
		public double missingG() {
			double sum = fGrade + sGrade + tGrade;
			double missing = 60 - sum;
			return missing;
			
		}
		
	}
	
