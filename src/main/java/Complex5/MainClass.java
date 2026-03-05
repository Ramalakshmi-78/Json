package Complex5;

import java.io.File;
import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;



public class MainClass {

	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
		// TODO Auto-generated method stub
		ObjectMapper mapper = new ObjectMapper();

        File file = new File("src/main/resources/Complex5.json");

        Ecommerce main = mapper.readValue(file, Ecommerce.class);
        
        System.out.println("Ecommerce platform name : "+ main.getEcommercePlatform());
        
        for(UserDetails us :main.getUsers()) {
        	for(Orders order : us.getOrders()) {
        		System.out.println("Order id : "+order.getOrderId());
        		System.out.println("Order date : "+order.getDate());
        		System.out.println("Order status : "+order.getStatus());
        
        Payment pay = order.getPayment();
        	System.out.println("Method : "+ pay.getMethod());
        	System.out.println("Transaction Id : "+pay.getTransactionId());
        	System.out.println("Amount : "+pay.getAmount());
        }
        	
        }
        
	}

}
