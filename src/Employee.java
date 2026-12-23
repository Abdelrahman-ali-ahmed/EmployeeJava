import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Employee {
    /// attributes
////////////////////////////////
    private int id, gender;
    private String name, email, phone, title;
    private double salary;
    private static int counter = 1;
    Scanner scanner = new Scanner(System.in);

    /////////////////////////////////////
    //construct
///////////////////////////////
    Employee() {
    }

    Employee(Scanner s) {
        this.id = counter++;
        this.name = validName(s);
        this.email = validEmail(s);
        this.phone = validPhone(s);
        this.salary = validSalary(s);
        this.title = validTitle(s);
        this.gender = validType(s);
    }

    //////////////////////////////////
// getter& setter
/////////////////////////////////
    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setGender(int gender) {
        this.gender = gender;
    }

    public String getName() {
        return this.name;
    }

    public double getSalary() {
        return this.salary;
    }

    public String getEmail() {
        return this.email;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getTitle() {
        return this.title;
    }

    public int getGender() {
        return this.gender;
    }

    public int getId() {
        return this.id;
    }

    ///////////////////////////////////////////////////////
// validating
/////////////////////////////////////////////
   static  public String validName(Scanner s) {
        String n;
        s.nextLine();
        while (true) {
            try {
                System.out.print("inter Employee name :");
                n = s.nextLine();
                if (!n.trim().isEmpty()) {
                    return n;
                } else {
                    throw new IllegalArgumentException("inter valid name ");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        }
    }
    public String validEmail(Scanner s) {
        String em;
        while (true) {
            try {
                System.out.print("inter Employee Email :");
                em = s.nextLine();
                if (em != null && em.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                    return em;
                } else {
                    throw new IllegalArgumentException("inter valid Email ");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        }
    }
    public String validPhone(Scanner s) {
        String p;
        while (true) {
            try {
                System.out.print("inter Employee phone : ");
                p = s.nextLine();
                if (!p.trim().isEmpty() && p.matches("^01[0125][0-9]{8}$")) {
                    return p;
                } else {
                    throw new IllegalArgumentException("inter valid phone number  ");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        }
    }
    public String validTitle(Scanner s) {
        String t;
        s.nextLine();
        while (true) {
            try {
                System.out.print("inter Employee Title : ");
                t = s.nextLine();
                if (!t.trim().isEmpty()) {
                    return t;
                } else {
                    throw new IllegalArgumentException("inter valid title  ");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        }
    }
    public int validType(Scanner s) {
        int t;
        while (true) {
            try {
                System.out.print("inter Employee gender : ");
                t = s.nextInt();
                switch (t) {
                    case 1, 2:
                        return t;
                    default:
                        throw new IllegalArgumentException("inter valid employee gender ");
                }

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        }
    }
   static public double validSalary(Scanner s) {
        double sa;
        while (true) {
            try {
                System.out.print("inter Employee salary : ");
                sa = s.nextDouble();
                if (sa > 0) {
                    return sa;
                } else {
                    throw new IllegalArgumentException("inter valid employee salary   ");
                }


            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        }
    }
/////////////////////////////////////////////////
///displayInfo
////////////////////////////////////////////////
 public void displayinfo(){
    System.out.println("/////////////////////////////////////////////");
    System.out.println("ID: "+this.id);
    System.out.println("Name: "+this.name);
    System.out.println("Email: "+this.email);
    System.out.println("Title: "+this.title);
    System.out.println("Phone: "+this.phone);
    System.out.println("Salary: "+this.salary);
    System.out.println("Gender :"+(gender==1?"male":"Female"));

}
///////////////////////////////////////////////////////
////delete employee
//////////////////////////////////////////////
static void deleteEmployee(Scanner s, ArrayList<Employee>ems){
    int choice ;
    while(true){
        try {
            System.out.println("1:deleting by name.");
            System.out.println("2:deleting by ID.");
            System.out.print("inter your choice: ");
            choice=s.nextInt();
            if(choice==1||choice==2){
                switch(choice){
                    case 1:
                        String name;
                        name=validName(s);
                        ems.removeIf(e->e.getName().equals(name));
                        boolean removed = ems.removeIf(e -> e.getName().equalsIgnoreCase(name));
                        if (!removed) {
                            System.out.println("Employee not found!");
                        }
                        break;
                    case 2:
                        while(true){
                            try{
                                int id;
                                System.out.print(" inter the id: ");
                                id=s.nextInt();
                                if (id < counter) {
                                    ems.removeIf(e->e.getId()==id);
                                    boolean removedID = ems.removeIf(e -> e.getId()==id);
                                    if (!removedID) {
                                        System.out.println("Employee not found!");
                                    }
                                    break;
                                }else {throw new IllegalArgumentException(" inter valid Choice");}
                            }catch(IllegalArgumentException e){
                                System.out.println(e.getMessage());
                            }

                        }


                }
                break;}else {throw new IllegalArgumentException(" inter valid ID");}
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }

}
static void Search(Scanner s, ArrayList<Employee>ems){
    int choice ;
    while(true){
        try {
            System.out.println("1:deleting by name.");
            System.out.println("2:deleting by ID.");
            System.out.print("inter your choice: ");
            choice=s.nextInt();
            if(choice==1||choice==2){
               switch (choice){
                   case 1:
                       String name =validName(s);
                       for (Employee em:ems){
                           if(em.getName().equals(name)){
                               em.displayinfo();
                           }
                       }
                       break;
                   case 2:
                       while(true){
                           try{
                               int id;
                               System.out.print(" inter the id: ");
                               id=s.nextInt();
                               if (id < counter) {
                                   for (Employee em:ems){
                                       if(em.getId()==id){
                                           em.displayinfo();
                                       }
                                   }

                                   break;
                               }else {throw new IllegalArgumentException(" inter valid ID ");}
                           }catch(IllegalArgumentException e){
                               System.out.println(e.getMessage());
                           }
                       }

               }

            break;
            }else {throw new IllegalArgumentException(" inter valid Choice ");}
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}
static void SearchBySalary(Scanner s, ArrayList<Employee>ems){
        double salary ;
                salary=validSalary(s);
                for(Employee em: ems){
                    if(em.getSalary()==salary){
                        em.displayinfo();
                    }
                }
    }
static ArrayList<String> Extractname (ArrayList<Employee> c){
        ArrayList<String> res=  c.stream().map(e->e.getName()).collect(Collectors.toCollection(ArrayList::new));
        return res;
    }
static void sortSalary(ArrayList<Employee> c) {
        c.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .forEach(e -> System.out.println(
                        "Name: " + e.getName() + " Salary: " + e.getSalary()
                ));
    }
static void averageSalary (ArrayList<Employee> c){
        ArrayList<Double> arr= c.stream().map(e->e.getSalary()).collect(Collectors.toCollection(ArrayList::new));
        double average,sum=0;
        for(int i=0;i<arr.size();i++){
            sum+=arr.get(i);
        }
        average=sum/arr.size();
        System.out.println("average: "+ average);
    }
static String validPath(Scanner s) {
        String path;
        while (true){
            try {

                System.out.println("inter the path file");
                path = s.nextLine();
                if (path.matches("[a-zA-Z0-9_]+\\.txt")) {
                    return path;
                } else {
                    throw new IllegalArgumentException("inter valid name file");
                }
            }catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }

        }





    }
    static void writeEmployeeData(ArrayList<Employee> company, String path) {

        try (FileWriter writer = new FileWriter(path)) {

            for (Employee e : company) {

                String type;
                String extra;

                if (e instanceof Developer) {
                    type = "Developer";
                    extra = ((Developer) e).getProgrammingLanguage();

                } else if (e instanceof Manager) {
                    type = "Manager";
                    extra = String.valueOf(((Manager) e).getTeamSize());

                } else {
                    type = "Employee";
                    extra = "";
                }

                writer.write(
                        type + "|" +
                                e.getId() + "|" +
                                e.getName() + "|" +
                                e.getEmail() + "|" +
                                e.getPhone() + "|" +
                                e.getSalary() + "|" +
                                e.getTitle() + "|" +
                                e.getGender() + "|" +
                                extra + "\n"
                );
            }

            System.out.println("Data saved successfully!");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    static void readEmployeeData(ArrayList<Employee> company, String path) {

        File file = new File(path);

        if (!file.exists()) {
            return;
        }

        try (Scanner reader = new Scanner(file)) {

            while (reader.hasNextLine()) {

                String line = reader.nextLine();

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split("\\|", -1);

                String type = data[0];

                Employee e = null;

                switch (type) {

                    case "Developer":
                        Developer d = new Developer();
                        d.setProgrammingLanguage(data[8]);
                        e = d;
                        break;

                    case "Manager":
                        Manager m = new Manager();
                        m.setSizeTeam(Integer.parseInt(data[8]));
                        e = m;
                        break;

                    case "Employee":
                        e = new Employee();
                        break;

                    default:
                        System.out.println("Unknown employee type: " + type);
                        continue;
                }

                // Common employee attributes

                e.setId(Integer.parseInt(data[1]));
                e.setName(data[2]);
                e.setEmail(data[3]);
                e.setPhone(data[4]);
                e.setSalary(Double.parseDouble(data[5]));
                e.setTitle(data[6]);
                e.setGender(Integer.parseInt(data[7]));

                company.add(e);

                updateCounter(e.getId());
            }

            System.out.println("Employees loaded successfully!");

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error reading employee data: " + e.getMessage());
        }
    }
    static void countNumberOfEmployeeAndFile(ArrayList<Employee> c, String path){
        File file=new File(path);
        Employee e=null;
        int empNum=0,lines=0;
        try{
            if (file.exists() && file.isFile()){
                try (Scanner scanner=new Scanner(file)){
                    while (scanner.hasNextLine()){
                        String line=scanner.nextLine();
                        lines++;
                        char  state=line.toString().charAt(0);
                        switch (state) {

                            case 'I':
                                e = new Employee();
                                empNum++;
                                int id = Integer.parseInt(
                                        line.replace("ID: ", "")
                                );
                                e.setId(id);
                                break;

                            case 'N':
                                e.setName(line.replace("Name: ", ""));
                                break;

                            case 'S':
                                e.setSalary(Double.parseDouble(
                                        line.replace("Salary: ", "")
                                ));
                                break;

                            case '-':
                                if (e != null) {
                                    c.add(e);
                                    e = null;
                                }
                                break;
                        }


                    }
                }catch (NumberFormatException nu){
                    System.out.println(nu.getMessage());
                }


            }else {
                throw new IOException("file not exist ");
            }


        }catch (IOException er){
            System.out.println(er.getMessage());
        }
        System.out.println("number of lines :" +lines);
        System.out.println("number of Employee : "+ empNum);
    }
    static void updateCounter(int id) {
        if (id >= counter) {
            counter = id + 1;
        }
    }
}