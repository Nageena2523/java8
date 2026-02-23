package streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Employee {
	int id;
	String name;
	String dept;
	long salary;
	String city;
	private Object Id;
	
	
	public Employee(int id, String name, String dept, long salary, String city) {
		super();
		this.id = id;
		this.name = name;
		this.dept = dept;
		this.salary = salary;
		this.city = city;
	}
	
	
	
public int getid() {
		return id;
	}

public void setId(int id) {
		this.id = id;
	}

public String getName() {
		return name;
	}

public void setName(String name) {
		this.name = name;
	}

public String getDept() {
		return dept;
	}

public void setDept(String dept) {
		this.dept = dept;
	}

public long getSalary() {
		return salary;
	}

public void setSalary(long salary) {
		this.salary = salary;
	}

public String getCity() {
		return city;
	}

public void setCity(String city) {
		this.city = city;
	}
public Object getId() {
		return Id;
	}

public void setId(Object id) {
		Id = id;
	}



@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", dept=" + dept + ", salary=" + salary + ", city=" + city
				+ "]";
	}

public static void main(String[] args) {
		
		 Employee  e1= new  Employee(10,"nageena","java",100000,"hyderabd");
		 Employee  e2= new  Employee(11,"tazzu","python",150000,"banglore");
		 Employee  e3= new  Employee(12,"tasleema","java",160000,"chennai");
		 Employee  e4= new  Employee(13,"joshna","aws",170000,"mumbai");
		 Employee  e5= new  Employee(14,"kumari","java",180000,"hyderabad");
		 Employee  e6= new  Employee(15,"harika","java",190000,"chennai");
		 Employee  e7= new  Employee(16,"manogna","python",100000,"chennai");
		 Employee  e8= new  Employee(17,"madari","java",110000,"hyderabad");
		 Employee  e9= new  Employee(18,"nazma","java",100000,"banglore");
		 Employee  e10= new  Employee(19,"naseeha","java",100000,"chennai");
		 List<Employee> list= Arrays.asList(e1,e2,e3,e4,e5,e6,e7,e8,e9,e10);
		 Comparator<Employee>byName=(o1,o2)->o1.name.compareTo(o2.name);
		 Collections.sort(list, byName);
		 list.stream().forEach(System.out::println);
		 
		 
		                 list.stream()
		                 .filter(E->E.salary!=0)       // .filter(E->E.salary!=0)
		                 .map(E->E.salary)                 //.map(E->E.salary*2)
		                 .sorted()
		                 .distinct()
		                 .limit(5)
		                 .skip(1)
		                 
		                 .forEach(E->System.out.println(E));
		                 System.out.println("===============================================");
		                 list.stream(). forEach(E->System.out.println(E)); 
		                 System.out.println("========collect==========================");
		 List<Employee>  employeelist  =list.stream().filter(E->E. salary!=0).collect(Collectors.toList());
		 System.out.println(employeelist);
		 System.out.println("======min====================");
	          long minsalary = list.stream().mapToLong(E->E.salary).min().getAsLong();
	          System.out.println("min salary::"+minsalary);
	         long  maxsalary  = list.stream().mapToLong(E->E.salary).max().getAsLong();
	           System.out.println("max salary::"+maxsalary);
	           System.out.println("====count=======================");
	         long count    = list.stream().count();
	         System.out.println(count);
	         long sum  = list.stream().mapToLong(E->E.salary).sum();
	           System.out.println("salary sum::"+sum);
	           System.out.println("===========matchoperations=========================");
	          boolean anymatch  = list.stream().anyMatch(E->E. dept == "java");
	            System.out.println(anymatch);
	           boolean allmatch = list.stream().allMatch(E->E.id==13);
	           System.out.println(allmatch);
	          boolean nonematch =list.stream().noneMatch(E->E.salary==100000);
	          System.out.println(nonematch);
	          System.out.println("=========find operations====================");
	         Optional<Employee> findany  =  list.stream().findAny();
	         System.out.println(findany.get());
	        Optional<Employee>  findfirst  = list.stream().findFirst();
	              System.out.println(findfirst.get());
	             
	long secondhighestsalary = list.stream().map(E->E.getSalary())
           	                             .distinct()
           	                             .sorted(Comparator.reverseOrder())
           	                             .skip(1)
           	                             .findFirst().get();
	 System.out.println("secondhighestsalary::"    +secondhighestsalary);
	   long  Count = list.stream().filter(E->E.getDept().equals("java")).count();
	   System.out.println( Count);
          long deptcount = list.stream()
                        .map(E->E.getDept())
			            .distinct()
	                    .count();
          System.out.println("dept count::"+deptcount);
          
          
          }
	
	
	

}
