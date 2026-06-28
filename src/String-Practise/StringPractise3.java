/*Question: Product Code Analyzer
String product = "   SAMSUNG-GALAXY-S25-256GB-BLACK   ";
Print the following:
Original          : [   SAMSUNG-GALAXY-S25-256GB-BLACK   ]
Trimmed           : [SAMSUNG-GALAXY-S25-256GB-BLACK]
Length            : ?
Brand             : ?
Series            : ?
Model             : ?
Storage           : ?
Color             : ?
Lowercase         : ?
Uppercase         : ?
Starts with SAM?  : ?
Ends with BLACK?  : ?
Contains 256?     : ?
First Char        : ?
Last Char         : ?/* */

public class StringPractise3 {
public static void main(String[] args) {
  String product =  "   SAMSUNG-GALAXY-S25-256GB-BLACK   ";
  /*first we will trim this string*/ 
  String trimmed = product.trim();
  
  int length = trimmed.length();
  int indexOfBrand1_ = trimmed.indexOf('-');
  int indexOfModel2_ = trimmed.indexOf('-', indexOfBrand1_+1);
  int indexOfSeries3_= trimmed.indexOf('-',indexOfModel2_+1);
  int indexOfStorage4_=trimmed.indexOf('-', indexOfSeries3_+1);

  char firstCharacter= trimmed.charAt(0);
  char lastCharacter = trimmed.charAt(length-1);

  String upperCase = trimmed.toUpperCase();
  String lowerCase = trimmed.toLowerCase();
  String brand =trimmed.substring(0, indexOfBrand1_);
  String series = trimmed.substring(indexOfModel2_+1, indexOfSeries3_);
  String model = trimmed.substring(indexOfBrand1_+1, indexOfModel2_);
  String storage = trimmed.substring(indexOfSeries3_+1, indexOfStorage4_);
  String colour = trimmed.substring(indexOfStorage4_+1);

  
  boolean containS = trimmed.contains("256");
  boolean startswith= trimmed.startsWith("SAM");
  boolean endswith = trimmed.endsWith("BLACK");

  System.out.println("Original = " + product);
  System.out.println("Trimmed = " + trimmed);
  System.out.println("Length = " + length);
  System.out.println("Brand = " + brand);
  System.out.println("Series = " + series);
  System.out.println("Model = " + model);
  System.out.println("Storage = " + storage);
  System.out.println("Colour = " + colour);
  System.out.println("Lowercase = " + lowerCase);
  System.out.println("Uppercase = " + upperCase);
  System.out.println("Starts with SAM =" + startswith);
  System.out.println("Ends with BLACK " + endswith);
  System.out.println("Contains 256 = " + containS);
  System.out.println("First Character = " + firstCharacter);
  System.out.println("last Character = " + lastCharacter);
} 
}
