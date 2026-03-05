package OnlineShoppingCard;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class MainClass {

	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
		
		ObjectMapper mapper = new ObjectMapper();

        File file = new File("src/main/resources/Online.json");

        Cart main = mapper.readValue(file, Cart.class);

        System.out.println("User Name: " + main.getUser().getName());
        System.out.println("First Product: " + main.getItems().get(0).getName());
    }
}

	
