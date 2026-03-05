package EmployeeManagement;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;


public class MainClass {

	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
		// TODO Auto-generated method stub
		ObjectMapper mapper = new ObjectMapper();

        File file = new File("src/main/resources/EmployeeManagement.json");

        Company main = mapper.readValue(file, Company.class);
        
        System.out.println("Company name : "+ main.getCompany());
        System.out.println("Empolyee details : "+main.getEmployees());

	}

}
