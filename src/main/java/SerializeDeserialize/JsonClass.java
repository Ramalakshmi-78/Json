package SerializeDeserialize;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;


public class JsonClass {

	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
		// TODO Auto-generated method stub


		List<Details> list = new ArrayList<>();
		list.add(new Details("Lakshmi", 101));
		list.add(new Details("Ravi", 102));
		list.add(new Details("Priya", 103));

		ObjectMapper mapper = new ObjectMapper();

       String json = mapper.writeValueAsString(list);
       
       System.out.println(json);
        
	}

}
