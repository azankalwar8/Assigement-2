import java.util.Scanner ;
    public class inttobinary c {
        public static String Conv(int Dec) {
            int rem=0;
        //    int i=0;
            int a[]=new int [8];
            String ans="";
while(Dec>0){
    rem= Dec%2;
        // a[i] = rem;
        //i++;
        ans=rem+ans;
        Dec=Dec/2;
        }
 
    return ans;
    }


public static void main (String [] args){
    System.out.println("---WELCOME TO DECIMAL TO BINAY CONVETION PROGRAM---");
    System.out.println("Enter Decimal value: ");
    Scanner input = new Scanner(System.in);
        int Dec = input.nextInt();
        String Answer= Conv(Dec);
    System.out.println(Answer);
}
    }