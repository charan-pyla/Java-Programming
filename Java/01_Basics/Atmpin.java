import java.util.Scanner;
class Atmpin{
public static void main(String[]args){

Scanner sc =new Scanner(System.in);

int correctpin = 943781;

for(int i=1;i<=5;i++){
System.out.println("enter the pin");
int pin = sc.nextInt();

if(pin==correctpin){
System.out.println("u got the access");
break;}

else{
System.out.println("the password is wrong");
}

if(i ==5){
System.out.println("the card is blocked");
}

}
}
}
