import java.util.Scanner; // import the scanner class 
public class MadLib  // adding a class name 
{
  public static void main(String[] args) // the main method 
  {
    Scanner sc = new Scanner(System.in); // initiate the Scanner Class
    String madLib = "I went to the animal named: <noun>; the <noun> and the <number> beasts were there."; 
    /* creating a string variable containing our mad lib 
    using <> to make the parts we need to change more known
    and to make parsing easier.
    */
    while (madLib.contains("<")) {  //using a while loop using contains as the method to tell the system to keep running the below code until it cannot recognize "<" symbol
    int startPartOfSpeech = madLib.indexOf("<"); 
    int endPartOfSpeech = madLib.indexOf(">");
    // above used the indexOf method to find the integer values between the < and > signs 
    String partOfSpeech = madLib.substring(startPartOfSpeech +1, endPartOfSpeech); // using substring method to find the actual "word" inside the <> and storing it in a variable
    System.out.println("Enter a: " + partOfSpeech); // asking the user to enter the certain part of speech
    String userWord = sc.nextLine(); // storing the user's input in a variable 
    String firstPart = madLib.substring(0, startPartOfSpeech); 
    /* Find the part before the part of speech using substring from 0, to the < sign
     and doing the same thing below starting at > and ending at the last letter
    */
    String lastPart = madLib.substring(endPartOfSpeech + 1, madLib.length());
    madLib = firstPart + userWord + lastPart; // changing the value of madLib to the new value concatenated into it
  }
  System.out.println(madLib); // print out the final full mad lib
  sc.close();
}
}
