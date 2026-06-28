public class StringPractise2 {
    /*String email = "   Akash.Sharma123@Accenture.COM   ";
Without using loops, arrays, regex or split(), print the following:
Original       : [   Akash.Sharma123@Accenture.COM   ]
Trimmed        : [Akash.Sharma123@Accenture.COM]
Length         : ?
Username       : ?
Company        : ?
Extension      : ?
Lowercase      : ?
Uppercase      : ?
Starts with A? : ?
Ends with COM? : ?
Contains 123?  : ?
First Char     : ?
Last Char      : ?/* */
    
    public static void main(String[] args) {
    String email = "   Akash.Sharma123@Accenture.COM   ";
    String trimmed = email.trim();
    int length = trimmed.length();
    int atIndex = trimmed.indexOf('@');
    int dotIndex = trimmed.lastIndexOf('.');

    
    int trimmedLength = trimmed.length();
    String username = trimmed.substring(0, atIndex);
    String company = trimmed.substring(atIndex+1, dotIndex);
    String extension = trimmed.substring(dotIndex+1);
    String lowerCase = trimmed.toLowerCase();
    String upperCase = trimmed.toUpperCase();
    char firstCharacter= trimmed.charAt(0);
    char lastCharacter= trimmed.charAt(trimmedLength-1);
    boolean startsA = trimmed.startsWith("A");
    boolean endscom = trimmed.endsWith("COM");
    boolean contains123 =  trimmed.contains("123");

System.out.println("Email = " + email);
System.out.println("Trimmed = " + trimmed);
System.out.println("Length = " + length);
System.out.println("Username = " + username);
System.out.println("Company = " + company);
System.out.println("Extension = " + extension);
System.out.println("Lower case = " + lowerCase);
System.out.println("Upper case = " + upperCase);
System.out.println("Starts with A = " +startsA);
System.out.println("Ends with COM = " + endscom);
System.out.println("Contains123 = " + contains123);
System.out.println("First Character = "+ firstCharacter);
System.out.println("Last Character = "+ lastCharacter);

        
    }
}
