package Complex4;
import java.io.File;
import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;


public class MainClass {

	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
	
		ObjectMapper mapper = new ObjectMapper();

        File file = new File("src/main/resources/Complex4.json");

        University main = mapper.readValue(file,University.class);
        
        System.out.println("University Name : "+ main.getUniversity());
        
        List<Departments> depart = main.getDepartments(); 

        for(Departments lo : depart) {
        	
        System.out.println("Department Name : "+ lo.getHead());
        System.out.println("Department Name : "+ lo.getName());
	}

}
}
