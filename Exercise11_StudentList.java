import java.util.ArrayList;
import java.util.Scanner;

public class Exercise11_StudentList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> students = new ArrayList<>();
        int choice;

        do{
            System.out.println("\n1.Add 2.Remove 3.View 4.Search 5.Count 6.Exit");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:
                    System.out.print("Name: ");
                    students.add(sc.nextLine());
                    break;

                case 2:
                    System.out.print("Remove name: ");
                    students.remove(sc.nextLine());
                    break;

                case 3:
                    for(String s : students)
                        System.out.println(s);
                    break;

                case 4:
                    System.out.print("Search name: ");
                    String name = sc.nextLine();
                    if(students.contains(name))
                        System.out.println("Found");
                    else
                        System.out.println("Not found");
                    break;

                case 5:
                    System.out.println("Total: " + students.size());
                    break;

                case 6:
                    System.out.println("Goodbye");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while(choice != 6);

        sc.close();
    }
}