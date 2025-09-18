import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Integer> Studentid = new ArrayList<>();
        HashMap<Integer, String> studentdata = new HashMap<>();
        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. add student ");
            System.out.println("2. view students ");
            System.out.println("3. remove student ");
            System.out.println("4.view a student ");
            System.out.println("5.exit");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("type student id");
                int id = sc.nextInt();

                sc.nextLine();

                System.out.println("type student name ");
                String name = sc.nextLine();


                Studentid.add(id);
                studentdata.put(id, name);

                System.out.println("Student added ");
            } else if (choice == 2) {
                System.out.println("\n---  students  ---");

                for (int id : Studentid) {
                    System.out.println("id : " + id + "\n" + "name : " + studentdata.get(id)+"\n");
                }
            } else if (choice == 3) {
                System.out.print("Enter Student ID to remove: ");
                int idd = sc.nextInt();

                if (Studentid.contains(idd)) {
                    Studentid.remove(Integer.valueOf(idd));
                    studentdata.remove(idd);
                    System.out.print("student removed ");
                } else {
                    System.out.print(" student not found ");
                }
            } else if (choice == 4) {
                System.out.print("Enter Student ID to view ");
                int id = sc.nextInt();

                if (Studentid.contains(id)) {
                    System.out.println(" name :" + studentdata.get(id));
                } else {
                    System.out.println("student not found ");
                }
            } else if (choice == 5) {
                System.out.println("👋 Exiting... Bye!");
                break;
            } else {
                System.out.println("invalid choice ");
            }
        }

    }
}