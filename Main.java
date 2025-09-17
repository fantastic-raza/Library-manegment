import java.util.Scanner;
import com.LibraryManegment.library;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        library lib =new library();
        Scanner sc =new Scanner(System.in);
        while (true){
            System.out.println("1>add book");
            System.out.println("2>add teacher member");
            System.out.println("3>add student member");
            System.out.println("4>issue bookk");
            System.out.println("5>return book");
            System.out.println("6>show available books");
            System.out.println("7>show history");
            System.out.println("8>exit");
            System.out.println("please chose an option");
            int i= sc.nextInt();
            if (i==8){
                System.out.println("thanks for visiting us");
                return;}
            switch (i){
                case 1:
                    System.out.println("please enter book id , book name , author name ");
                    int bookid= sc.nextInt();sc.nextLine();
                    String nameOfBook=sc.nextLine();
                    String nameOfAurthor=sc.nextLine();
                    lib.addbook(bookid,nameOfBook,nameOfAurthor);
                    break;
                case 2:
                    System.out.println("please enter teacher id and teacher name");
                    int teacherId= sc.nextInt(); sc.nextLine();
                    String teacherName = sc.nextLine();
                    lib.addmemberteacher(teacherId,teacherName);
                    break;
                case 3:
                    System.out.println("please enter the student's id and name");
                    int sId =sc.nextInt(); sc.nextLine();
                    String studentName= sc.nextLine();
                    lib.addmemberstudent(sId,studentName);
                    break;
                case 4:
                    System.out.println("please enter yoour member id and book id");
                    int memId= sc.nextInt();
                    int bookId= sc.nextInt();
                    lib.issuebook(bookId,memId);
                    break;
                case 5:
                    System.out.println("please enter the id for book you wanna retrun");
                    int id=sc.nextInt();
                    lib.returnbook(id);
                    break;
                case 6:
                    lib.showAvailableBooks();
                    break;
                case 7:
                    lib.history();
                    break;
            }
        }
    }
}