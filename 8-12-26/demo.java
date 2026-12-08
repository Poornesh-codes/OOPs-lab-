import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
class PatientRecord<T1,T2>
{
   T1 PatientId;
   T2 DoctorAssigned;
   void AddRecords(T1 Pa, T2 d){
      PatientId = Pa;
      DoctorAssigned = d;
     }
   void displayRecord(){
      System.out.println("patient  id :"+PatientId);
      System.out.println("Doctor Assigned:"+DoctorAssigned);
      }
      
}
class demo{
   public static void main(String[] args)throws IOException{
      PatientRecord<String,String> P1 = new PatientRecord<String,String>();
      PatientRecord<String,String> P2 = new PatientRecord<String,String>();
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

      
     
      System.out.println("enter pid");
      String p = br.readLine();
      System.out.println("enter doctor assigned");
      String d = br.readLine();
      P1.AddRecords(p,d);
      
      System.out.println("enter pid");
      String p2 = br.readLine();
      System.out.println("enter doctor assigned");
      String d2 = br.readLine();
      P2.AddRecords(p2,d2);
      P1.displayRecord();
      System.out.println("enter doctor assigned");
      P2.displayRecord();
     }
}
      
       
   