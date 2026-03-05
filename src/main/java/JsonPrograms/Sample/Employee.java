package JsonPrograms.Sample;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Employee {

		    private final int id;
		    private final String name;
		    public Salary sal;
		    
//		    public Employee() {
//		    }
		    
			// Constructor
		    public Employee(int id, String name,Salary sal) {
		        this.id = id;
		        this.name = name;
		        this.sal = sal;
		    }

		    // Getters
		    public int getId() {
		        return id;
		    }

		    public String getName() {
		        return name;
		    }

//		    public static void main(String[] args) {
//
//		        Employee emp = new Employee(101, "Lakshmi");
//
//		        System.out.println(emp.getId());
//		        System.out.println(emp.getName());
//		    }
		}


