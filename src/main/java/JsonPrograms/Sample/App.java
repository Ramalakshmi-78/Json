package JsonPrograms.Sample;

import java.io.File;

import com.fasterxml.jackson.databind.ObjectMapper;

import Complex5.Ecommerce;
import CrmSystem.Contact;
import CrmSystem.Crm;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;

public class App {
	
	    	    public static void main(String[] args) throws Exception {

	    	       /* Employee emp = new Employee(101, "Lakshmi");

	    	        JAXBContext context = JAXBContext.newInstance(Employee.class);

	    	        Marshaller marshaller = context.createMarshaller();

	    	        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

	    	        marshaller.marshal(emp, System.out);*/
	    	    //}
	    	
	    	
	    	//Java object to Json format
	    	
//	        Salary sal=new Salary(7800);
//	        Employee  student = new Employee(101, "Lakshmi",sal);
	    	    	ObjectMapper mapper = new ObjectMapper();

	    	        File file = new File("src/main/resources/CrmSystem.json");

	    	        Crm main = mapper.readValue(file, Crm.class);
	    	        
	    	        System.out.println("Crm Id : "+ main.getCrmId());
	    	        System.out.println("Organization "+ main.getOrganization());
	    	        
	    	        for(Contact con : main.getContacts()) {
	    	        	System.out.println("Id : "+con.getId());
	    	        	System.out.println("name : "+con.getName());
	    	        	System.out.println("Id : "+con.getEmail());
	    	        	System.out.println("Id : "+con.getPhone());
	    	        	
	    	        }
	    	        

	        //String json = mapper.writeValueAsString(student);

	       
	    }
}

    