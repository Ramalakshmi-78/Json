package SerializeDeserialize;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class SerializeClass {

	public static void main(String[] args) throws IOException {
		
		List<Details> list = new ArrayList<>();
		list.add(new Details("Lakshmi", 101));
		list.add(new Details("Ravi", 102));
		list.add(new Details("Priya", 103));
		
		
		FileOutputStream file = new FileOutputStream("D:\\JsonFolder\\Details.txt");
		ObjectOutputStream ob = new ObjectOutputStream(file);
		ob.writeObject(list);
		
		System.out.println("Serialized..");
		
			}

}
