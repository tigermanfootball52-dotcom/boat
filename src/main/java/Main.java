import java.util.Scanner;

public class Main 
{
        //Think of a real world object 
        //identify the variables and methods
        //design the class and call objects and the methods from the client / main / driver class
    public static void main(String[] args) 
    {

        Boat mothership = new Boat();
        System.out.println(mothership.toString());
        mothership = new Boat("Bennington", "Pontoon", 2018, 4);          
        mothership.setMake("Nautique");
        mothership.setModel("Super Air G23 Paragon");
        mothership.setYear(2024);
        mothership.setMPG(8);
        System.out.println(mothership.getMake());
        System.out.println(mothership.getModel());
        System.out.println(mothership.getYear());
        System.out.println(mothership.getMPG());
    }
}