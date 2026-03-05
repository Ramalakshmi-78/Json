package SerializeDeserialize;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.List;

public class Deserialize {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		// TODO Auto-generated method stub
		FileInputStream files = new FileInputStream("D:\\JsonFolder\\Details.txt");
		ObjectInputStream obj = new ObjectInputStream(files);
		
		List<Details> de = (List<Details>) obj.readObject();
		for(Details d : de) {
		System.out.println("Name : "+d.getName());
		System.out.println("Id : "+d.getId());
		}
	}

}
