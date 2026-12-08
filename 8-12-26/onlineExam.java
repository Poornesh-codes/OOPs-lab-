import java.util.Scanner;
enum result{
   PASS,FAIL,ABSENT
}
class student{
   String usn;
   String name;
   int Marks;
   result ResultStatus;
   student(String u,String n , int ma){
      usn=u;
      name=n;
      Marks=ma;
      int m = ma;
      if(m==-1){
      ResultStatus = result.ABSENT;
      }
      else if(m>40){
         ResultStatus = result.PASS;
         }
      else{
         ResultStatus=result.FAIL;
         }
      }
 void display(){
   System.out.println("usn"+usn);
   System.out.println("name"+name);
   System.out.println("usn"+usn);
   int m=Marks;
   if(m==-1){
      System.out.println("absent");
      }
      
   else{
      System.out.println("marks"+m);
   }
   System.out.println("result Status"+ResultStatus);
}
}
class onlineExam
{
   public void main(String[] args){
      Scanner s = new Scanner(System.in);
      System.out.println("usn name and marks");
      String usn = s.next();
      String name = s.next();
      int marks = s.nextInt();
      student st = new student(usn,name,marks);
      st.display();
      s.close();
      }
}   