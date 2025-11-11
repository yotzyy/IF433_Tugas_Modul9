package week09.adhityo.id.ac.umn;

public class c implements a, b { 
    public void displayA() { 
        System.out.println("Display A"); 
    }

    public void displayB() { 
        System.out.println("Display B"); 
    }

    public static void main(String[] args) { 
        c C = new c(); 
        C.displayA(); 
        C.displayB(); 
    }
}