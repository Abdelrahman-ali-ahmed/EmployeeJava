import java.util.Scanner;

public class Manager extends Employee {
    int teamSize;
   Manager(Scanner s){
    super(s);
    teamSize=validTeamSize(s);
}
    public void setSizeTeam(int teamSize){this.teamSize=teamSize;}
    public int getTeamSize(){return this.teamSize;}
    public int validTeamSize(Scanner s){
    int ts;
    while(true){
        try{  System.out.print("inter Manager Team Size ");
        ts= s.nextInt();
        if (ts>0){
         return  ts;
        }else{
            throw new IllegalArgumentException(" inter valid team size ");
        }
        }
        catch ( IllegalArgumentException e){
            System.out.println( e.getMessage());
        }
    }
    }

    Manager() {
        super();
    }
    @Override
    public void displayinfo() {
        super.displayinfo();
        System.out.println("Team size : "+ teamSize );
        System.out.println("/////////////////////////////////////////////");
    }
}
