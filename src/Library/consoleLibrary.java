package Library;

import java.util.Scanner;
import Classes.Pet;
import java.util.ArrayList;

public class consoleLibrary {
    private static Scanner scanner = new Scanner(System.in);
    private static final int MIN = 0, MAX = 100;

    public static String inputString(String message){
        System.out.println(message);
        return scanner.next();
    }

    public static String inputString(String message, int min, int max){
        String text = inputString(message);
        if(text.length() >= min && text.length() <= max)
            return text;
        System.out.println("Error! Text lenght must be >= " + min + " and <= " + max);
        return inputString(message,min,max);
    }

    public static int inputInt(String message){
        System.out.println(message);
        while(!scanner.hasNextInt()){
            System.out.println("Error! Please enter a number");
            scanner.next();
        }
        return scanner.nextInt();
    }

    public static int inputInt(String message, int min, int max){
        int num = inputInt(message);
        if(num >= min && num <= max)
            return num;
        System.out.println("Error! Number must be >= " + min + " and <= " + max);
        return inputInt(message,min,max);
    }

    public static int checkInt(int num, boolean IsMinCheck, boolean IsMaxCheck){
        if(num < MIN && IsMinCheck)
            return MIN;
        if(num > MAX && IsMaxCheck)
            return MAX;
        return num;
    }
    public static int checkInt(int num, String ErrorMessage, boolean IsMinCheck, boolean IsMaxCheck){
        if(num < MIN && IsMinCheck) {
            System.out.println(ErrorMessage);
            return -1;
        }
        else if(num > MAX && IsMaxCheck) {
            System.out.println(ErrorMessage);
            return -1;
        }
        else if((num < MIN || num > MAX)&& IsMinCheck && IsMaxCheck){
            System.out.println(ErrorMessage);
            return -1;
        }
        return num;
    }

    public static String checkString(String text, boolean isMinCheck, boolean isMaxCheck) {
    
    if (text == null || text.trim().isEmpty() || 
       (isMinCheck && text.length() < MIN) || 
       (isMaxCheck && text.length() > MAX)) {
        return null;
    }
    return text;
    }
    public static String checkString(String text, int min, int max){
        if(text == null || text.isEmpty() || text.length() < min || text.length() > max)
            return null;
        return text;
    }

    public static void showSeparator(String separator){
        System.out.println(separator.repeat(40));
    }

    public static void stopScanner(){
        scanner.close();
    }

    public static boolean isEmptyMessage(ArrayList<Pet> pets){
        if(pets.isEmpty()){
            System.out.println("Array is empty");
            return true;            
        }
        return false;
    }
    public static boolean isSelectedIndex(int selectedIndex){
        if(selectedIndex == -1){
            System.out.println("Error! You haven't selected any pet");
            return true;
        }
        return false;
    }
    public static void showPets(ArrayList<Pet> pets){
        int i = 1;
        for(Pet pet: pets){
            System.out.println(i+") "+pet.getShortDescription() + " status:" + pet.getStatus());
            i++;
        }
    }
}