package DatabaseToJson;

import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

public class ConvertJson {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		List<Details1> list = DbConnection.getStudents();
		
		ObjectMapper obj =new ObjectMapper();
		
		String json = obj.writeValueAsString(list);
		
		System.out.println(json);
		
		
	}

}
