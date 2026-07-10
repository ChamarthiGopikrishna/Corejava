package features;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.LongSummaryStatistics;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import Streams.Employee;

public class collectorsTest {
	public static void main(String[] args) {

        Employee e1 = new Employee(1, "Gopikrishna", 40000,"Corejava", "Male", "TCS");

        Employee e2 = new Employee(2, "Sagar", 35000,"MySql", "Male", "Infosys");

        Employee e3 = new Employee(3, "Vijay", 45000,"IT", "Male", "HCLTech");

        Employee e4 = new Employee(4, "Lokesh", 32000,"AWS", "Male", "TechMahindra");

        Employee e5 = new Employee(5, "Karuna Sri", 30000,"Medical Coding", "Female", "IKS");

        Employee e6 = new Employee(6, "neku ndhuku raa", 40000,"Corejava", "Male", "TCS");

        Employee e7 = new Employee(7, "ramu", 35000,"MySql", "Male", "Infosys");

        Employee e8 = new Employee(8, "suresh", 45000,"IT", "Male", "HCLTech");

        Employee e9 = new Employee(9, "ganesh", 32000,"AWS", "Male", "TechMahindra");

        Employee e10 = new Employee(10 , "Ramya", 30000,"Medical Coding", "Female", "care");


        List<Employee> list = Arrays.asList(e1, e2, e3, e4, e5,e6,e7,e8,e9,e10);
        ///--------------------------------toList(),toSet(),toMap(),----------------------------------
        List<String>deptList=list.stream()
                                  // .map(x->x.getDpet())
                                   .map(Employee::getDept)
                                   .collect(Collectors.toList());
        
        
        List<String> set= list.stream().map(Employee::getDept).collect(Collectors.toList());
        Map<Integer,String> map=list.stream().collect(Collectors.toMap(x->x.getId(), x->x.getName()));
        map.entrySet().stream().forEach(System.out::println);
        map.entrySet().stream().forEach(x->System.out.println(x.getKey()+"  "+x.getValue()));
        
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        
          //--------------------tocollect-------------------------------------------------------------------
        LinkedList<Employee> lik=list.stream().collect(Collectors.toCollection(()->new LinkedList<Employee>()));
          HashSet<Employee>hashset=list.stream().collect(Collectors.toCollection(HashSet::new));
          
         
          System.out.println("----------------------------------------------");
          //-------------------------------------------------------------------------------------joining---------------------
        String names =list.stream().map(Employee::getName).collect(Collectors.joining("<>"));
        System.out.println(names);
        // counting-------------------------------------------
        Long count=list.stream().collect(Collectors.counting());
        System.out.println(count);
  
        
        System.out.println("==============================================================");
        //----------------------------------------------collectingAndThen----------------------------
        ArrayList<Employee>Arrayyyy=list.stream()
            .collect(Collectors.collectingAndThen(Collectors.toList(), ArrayList::new));
         
        HashSet<Employee>hasss=list.stream()
            .collect(Collectors.collectingAndThen(Collectors.toSet(),HashSet::new));
        LinkedHashMap<Integer, String> linkhas = list.stream()
              .collect(Collectors.collectingAndThen(Collectors.toMap(Employee::getId, Employee::getName), LinkedHashMap::new));
        
        HashMap<Integer, Employee> hasssmap=list.stream()
            .collect(Collectors.collectingAndThen(Collectors.toMap(Employee::getId, Function.identity()), HashMap::new));
        
     hasssmap.entrySet().forEach(x->System.out.println(x.getKey()+""+x.getValue()));
     
     System.out.println("melukooo raa nidra nunchi baitaki vachi nerchuko.....le mundu nidra leraa. next sagar");
     /// --------maxBy(),----------minBy(),------------------------------------------------------------------
         
     Optional<Long>max=list.stream().map(Employee::getSalary).collect(Collectors.maxBy(Comparator.naturalOrder()));
     System.out.println("MAXIMUM"+max.get());
       Optional<Long>min=list.stream().map(Employee::getSalary).collect(Collectors.minBy(Comparator.naturalOrder()));
       System.out.println("MINUMUM"+min.get());
     
     
     //------------summingInt, SummingLong, summingavg,=========================================
       Long sum=list.stream().map(Employee::getSalary).collect(Collectors.summingLong(x->x));
       System.out.println("SUMM"+sum);
       double avg=list.stream().map(Employee::getSalary).collect(Collectors.averagingDouble(x->x));
     System.out.println("AVARAGe"+avg);
      ///----------------------------- SummerizingDoobule,int,avg,-------------------------------imp
      
          LongSummaryStatistics summRY=list.stream().collect(Collectors.summarizingLong(Employee::getSalary));
       System.out.println(summRY);
       
       
      //--------------------groupingBy--------------------------------------------------------
         Map<String, List<Employee>>mappp=list.stream().collect(Collectors.groupingBy(Employee::getGender));
         System.out.println(mappp);
         
         // partitinoingBy-------------------------------------------------imp
        Map<Boolean, List<Employee>> parti=list.stream().collect(Collectors.partitioningBy(x->x.getSalary()>30000));
     System.out.println(parti);
     
     
	}

}
