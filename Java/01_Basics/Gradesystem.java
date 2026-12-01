import java.util.Scanner;
class Gradesystem{
public static void main(String[]args){
Scanner sc = new Scanner(System.in);

System.out.println("enter the marks");
int marks = sc.nextInt();

if (marks >= 90){
System.out.println("grade A ");
}
else if(marks >=75){
System.out.println("grade b");
}	
else if(marks >=50){
System.out.println("grade c");
}

else {
System.out.println("not qualified");
}
}
}
