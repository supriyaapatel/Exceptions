package Exceptions;
import java.io.IOException;
public class Throws {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Throw ob =new Throw();
		try {
			ob.display();
		}
		catch(IOException e)
		{
			System.out.println("exception caught"+e.getMessage());
		}
	}

}
