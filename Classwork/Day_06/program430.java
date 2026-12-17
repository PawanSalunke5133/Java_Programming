import java.util.*;

class program430
{
    public static void main(String A[]) 
    {
        Stack <String> sobj = new Stack <String> ();

        sobj.push("Pune");
        sobj.push("Mumbai");
        sobj.push("Satara");
        sobj.push("Nashik");

        System.out.println(sobj);

        System.out.println(sobj.pop()); // pop kadun takte top chi string 
        System.out.println(sobj);

        System.out.println(sobj.peek()); // peek mule tatpurti nigte
        System.out.println(sobj);


    }
}