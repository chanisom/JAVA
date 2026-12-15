package ex_Exceptions;

public class ex_Exceptions {
	
	public static void func(String firstName, String lastName)throws ShortFirstName, ShortLastName {
		if(firstName == null || firstName.length()<2)
			throw new ShortFirstName();
		
		else if(lastName == null || lastName.length()<2)
			throw new ShortLastName();
		else
			System.out.println("שם: "+ firstName+" משפחה: "+lastName);
	}

	public static void main(String[] args) {
		String name = "ch";
		String lastName = "levi";
		
		try {
			
			func(null, lastName);
			
		} catch (ShortFirstName e) {
			System.out.println(e.getMessage());
		}
		catch (ShortLastName e) {
			System.out.println(e.getMessage());
		}
	}

}
