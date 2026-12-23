import java.util.Scanner;

public class Developer extends Employee {
   private String programmingLanguage;
   Developer(Scanner s){
       super(s);
       this.programmingLanguage=validProgramminglanguage(s);
   }
    Developer() {
        super();
    }
    public void  setProgrammingLanguage (String programmingLanguage){ this.programmingLanguage=programmingLanguage;}
    public  String getProgrammingLanguage(){return programmingLanguage;}
    public String  validProgramminglanguage(Scanner s){
       String programming;
       s.nextLine();
        while(true){
            try{
                System.out.print("inter your programming language :  ");
                programming=s.nextLine();
                if(programming.trim().matches("[a-zA-Z][a-zA-Z0-9+#.]*")){
                return programming;
                }
                else{
                    throw new IllegalArgumentException("Enter a valid programming language !");
                }
            }catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }

        }
    }

    @Override
    public void displayinfo() {
        super.displayinfo();
        System.out.println("Programming lanaguage : " + programmingLanguage);
        System.out.println("/////////////////////////////////////////////");
    }
}
