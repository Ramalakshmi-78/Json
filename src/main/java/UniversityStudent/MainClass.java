package UniversityStudent;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;

public class MainClass {


	public static void main(String[] args) throws StreamReadException, DatabindException, IOException  {
		// TODO Auto-generated method stub
		ObjectMapper mapper = new ObjectMapper();

        File file = new File("src/main/resources/UniversityStudent.json");

        University1 main = mapper.readValue(file, University1.class);
        
        System.out.println("Company name : "+ main.getUniversity());
        
        for(Departments1 em : main.getDepartments()) {
        	
        System.out.println("Department Id : "+ em.getDeptId());
        System.out.println("Department Name : "+ em.getName());
        
        }
       
}
}
