package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class CollectorsTest {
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
		 Employee  e10= new Employee(19,"naseeha","java",100000,"chennai");
		 List<Employee> list= Arrays.asList(e1,e2,e3,e4,e5,e6,e7,e8,e9,e10);
		 
		 //========================to list==========================================
		 
List<Employee>	javaEmpslist = list.stream().filter(x->x.getDept().equalsIgnoreCase("java"))
                                    .collect(Collectors.toList());
//===================to set========================================
  Set<String> depts   =list.stream()
        		          .map(x->x.getDept())
        		          .distinct()
        		          .collect(Collectors.toSet());
  
     //===============to map===================================
  
     Map<Integer, String>   map =list.stream()
                    		        .collect(Collectors.toMap(Employee::getid, Employee::getName));
                            System.out.println(map);
  Map<Integer, Employee>  empmap =list.stream()
            		                  .collect(Collectors.toMap(Employee::getid, Function.identity()));
            		System.out.println(empmap);
            		
            		
            		//============to collection()===============================
      LinkedList<Employee>  linkedlist  = list.stream()
            		  // .collect(Collectors.toCollection( ()->new LinkedList<Employee>()));
    		  .collect(Collectors.toCollection( LinkedList::new));
      
      //==========to Joining================================
       String names =list.stream()
                         .map(Employee::getName)
                         .collect(Collectors.joining("|"));
                   System.out.println(names);
   //==========counting()====================
        long count   =list.stream()
        		          .filter(x->x.getDept().equalsIgnoreCase("java"))
        		          .collect(Collectors.counting());
                     System.out.println(count);
                     
                     //========collecting and then=====================
   LinkedHashMap<Integer, Employee>   linkedhashmap =list.stream()
                        		.collect(Collectors.collectingAndThen(Collectors.toMap(Employee::getid, Function.identity()), LinkedHashMap::new));
        	
   //======maxBy& minBy======================
    Optional<Long> max   =list.stream()
                    		   .map(Employee::getSalary)
                    		   .collect(Collectors.maxBy(Comparator.naturalOrder()));
    Optional<Long> min   =list.stream()
 		   .map(Employee::getSalary)
 		   .collect(Collectors.minBy(Comparator.naturalOrder())); 
    //===========SummingInt,SummingLong,summingDouble================
            Double sum   =list.stream()
                         .map(Employee::getSalary)
                    	 .collect(Collectors.summingDouble(x->x));
            Long sum1    =list.stream()
  		                .map(Employee::getSalary)
  		                .collect(Collectors.summingLong(x->x));

          Integer sum3    =list.stream()
    		           .map(Employee::getid)
    		          .collect(Collectors.summingInt(x->x));
    //=====averagingInt,avaragingLong,avaragingDouble============
             Double avg       =list.stream()
                		  .map(Employee::getSalary)
                		  .collect(Collectors.averagingLong(x->x));
   
   //==========Summerizing=============  very important===========
    DoubleSummaryStatistics  dss   =  list.stream()
                     .map(Employee::getSalary)
                     .collect(Collectors.summarizingDouble(x->x));
    System.out.println("min::"+dss.getMin());
    System.out.println("max::"+dss.getMax());
    System.out.println("count::"+dss.getCount());
    System.out.println("avg::"+dss.getAverage());
    System.out.println("sum::"+dss.getSum());
   //====================groupby==========================
                  Map<String, List<Employee>> deptmap  =list.stream()
                            		                       .collect(Collectors.groupingBy(Employee::getDept));
                  System.out.println(deptmap);
                Map<String, Long >dept1 =list.stream()
            		                         .collect(Collectors.groupingBy(Employee::getDept, Collectors.counting()));
                             System.out.println(dept1);
     
      //===========partioning========================
                Map<Boolean, List<Employee>> partitionby   =list.stream()
                        		  .collect(Collectors.partitioningBy(x->x.getSalary()>100000)) ;
                           System.out.println( partitionby);
                           
       Map<String, Double>  deptavg   =list.stream()
                        		.collect(Collectors.groupingBy(Employee::getDept,Collectors.averagingDouble(Employee::getSalary)));  
       System.out.println(deptavg);
       
                            list.stream()
                           .collect(Collectors.toMap(Employee::getid, Employee::getName));
                        
                         
                         
                  
     
                   
            		 
                      
                          
    
    
    
	}
}











