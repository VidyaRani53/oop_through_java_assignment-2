package gecfest;
import java.util.*;
public class CodingContestRegistration extends College
{
public String rno,name,address,mail,mno;
public void getDetails()
{
Scanner s=new Scanner(System.in);
System.out.println("enter student roll no:");
rno=s.next();
System.out.println("enter student name:");
name=s.next();
System.out.println("enter student address:");
address=s.next();
System.out.println("enter student mail id:");
mail=s.next();
System.out.println("enter student mobile no:");
mno=s.next();
System.out.println("enter college name:");
cname=s.next();
System.out.println("enter college address:");
caddress=s.next();
System.out.println("enter college code:");
code=s.next();
}
public void display()
{
System.out.println("coding contest registration student details:");
System.out.println(rno+","+name+","+address+","+mail+","+mno+","+cname+","+caddress+","+code);
}}
