import java.lang.*;
public class RemoveCharacter 
{
public static void main(String[] args)
{
StringBuffer sbf = new StringBuffer("helloworld"); 
System.out.println("Before deletion string buffer: " +sbf);
// Remove characters from index 6 to 8 (exclusive) 
sbf.delete(5, 8);
System.out.println("After deletion string buffer is: "+ sbf);
}
}

