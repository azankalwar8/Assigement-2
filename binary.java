import java.util.Scanner ;
public class Binary{
    public static void main (String [] args){
    int rem=0;
    int i=0;
    int a[]=new int [8];
System.out.println("---WELCOME TO DECIMAL TO BINARY CONVETION PROGRAM---");
System.out.println("Enter Decimal value: ");
Scanner input = new Scanner(System.in);
int Dec = input.nextInt();
while(Dec>0){
    rem= Dec%2;
        a[i] = rem;
        i++;
        Dec=Dec/2;
        }
 for (int j = i - 1; j >= 0; j--) {
        System.out.print(a[j]);
        }
    }
}