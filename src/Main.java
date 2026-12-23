import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<Employee> company = new ArrayList<>();
        String path=Employee.validPath(s);
        Employee.readEmployeeData(company,path);
        int numberCase;
        int numberCase2;
        do {
            System.out.println("\n===== Employee Management =====");
            System.out.println("1: Add Employee");
            System.out.println("2: Display All Employees");
            System.out.println("3: Delete Employee");
            System.out.println("4: Search Employee");
            System.out.println("5: Find by salary ");
            System.out.println("6: extract name" );
            System.out.println("7: sort by salary " );
            System.out.println("8: average salary " );
            System.out.println("9: Exit");
            System.out.print("Enter your choice: ");
            numberCase = s.nextInt();

            switch (numberCase){
                case 1:
                    System.out.println("1: Developer");
                    System.out.println("2: Manager");
                    numberCase2 = s.nextInt();
                    while (numberCase2 > 2 || numberCase2 <= 0) {
                        System.out.println("Enter a valid choice:");
                        numberCase2 = s.nextInt();
                    }
                    Employee e=null ;
                    if(numberCase2==1){
                        e=new Developer(s);
                    }else if(numberCase2==2){
                        e=new Manager(s);
                    }
                    company.add(e);
                    System.out.print("added employee successfully  ");
                    break;

                case 2:
                    if (company.isEmpty()) {
                        System.out.println("No employees available!");
                        break;
                    }
                    for(Employee c : company){
                        c.displayinfo();
                    }
                    break;

                case 3:
                    Employee.deleteEmployee(s,company);
                    break;
                case 4:
                    Employee.Search(s,company);
                    break;
                case 5:
                    Employee.SearchBySalary(s,company);
                    break;
                case 6:
                    Employee.Extractname(company).stream().forEach(c->System.out.println("name:"+c));
                    break;
                case 7:
                    Employee.sortSalary(company);
                    break;
                case 8:
                    Employee.averageSalary(company);
                    break;

                case 9:
                    System.out.println("Goodbye!");
                    break;
            }
        }while(true);

    }




}