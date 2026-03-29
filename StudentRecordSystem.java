import java.util.Scanner;

public class StudentRecordSystem {
    static String[] students= new String[100];
    static int count= 0;
    
    public static void addStudent(Scanner sc){
        System.out.println("enter student name:");
        String name = sc.nextLine();
        students[count]= name;
        count++;
        System.out.println("enterd sucessfully");
    }
    
    public static void viewStudents(){
        if(count==0){
            System.out.println("no student data");
        }
        else{
            for(int i=0;i<count;i++){
                System.out.println((i+1)+". "+students[i]);
            }
        }
    }
    
    public static void deleteStudent(Scanner sc){
        viewStudents();
        if(count==0){
            return;
        }
        System.out.println("no to be deleted:");
        int num = sc.nextInt();
        sc.nextLine();
        
        if(num<=count&&num>0){
            for(int i=num-1;i<count;i++){
                students[i]=students[i+1];
            }
             count--;
                System.out.println("deleted succesfully");
        }
        else{
                System.out.println("invalid no");
            }
        
    }
    
    public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          int choice;
          
          while(true){
               System.out.println("\n--- Student Record System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Exit");
            
            System.out.print("enter choice:");
            choice=sc.nextInt();
            sc.nextLine();
            
            switch (choice) {
                case 1:
                    addStudent(sc);
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    deleteStudent(sc);
                    break;

                case 4:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
          }
    }

}