package features;

public class Department  implements HR,TeamLead{

	@Override
	public String company() {
	
		return "wipro";
	}
	public  String role() {
		return "Human Resource";
	}


}
