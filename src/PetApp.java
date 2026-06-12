import java.util.ArrayList;
import Classes.*;
import Library.consoleLibrary;

public class PetApp {
    public static void main(String[] args) throws Exception {
        ArrayList<Pet> pets = new ArrayList<>();
        int selectedIndex = -1, choice = -1;
        boolean running = true;
        while(running){
            consoleLibrary.showSeparator("#");
            System.out.println("=== System digital pet==="+
            "\n1.Create new pet"+
            "\n2.Show all pets"+
            "\n3.Choice pet from array"+
            "\n4.View information about the selected pet"+
            "\n5.Make voice"+
            "\n6.Interact"+
            "\n7.Put to sleep"+
            "\n8.Wake up"+
            "\n9.Celebrate a birthday"+
            "\n10.Change energy"+
            "\n0.Exit the app");
            choice = consoleLibrary.inputInt("Enter your choice: ", 0, 10);
            consoleLibrary.showSeparator("=");
            switch (choice) {
                case 1:{
                    System.out.println("Who would you like to add?\n1.Cat\n2.Dog\n3.Rabbit\n0.Back to menu");
                    choice = consoleLibrary.inputInt("Enter your choice: ", 0, 3);
                    switch(choice){
                        case 1:{
                            pets.add(new Cat(consoleLibrary.inputString("Enter the name: "), 
                            consoleLibrary.inputString("Enter the favorite food: "), 
                            consoleLibrary.inputInt("Enter climbing skill: ", 0, 100)));
                            break;
                        }
                        case 2:{
                            pets.add(new Dog(consoleLibrary.inputString("Enter the name: "), 
                            consoleLibrary.inputString("Enter the favorite food: "), 
                            consoleLibrary.inputInt("Enter bark volume: ", 0, 100)));
                            break;
                        }
                        case 3:{
                            pets.add(new Rabbit(consoleLibrary.inputString("Enter the name: "), 
                            consoleLibrary.inputString("Enter the favorite food: "), 
                            consoleLibrary.inputInt("Enter jump power: ", 0, 100)));
                            break;
                        }
                        default:
                            break;
                    }
                    break;
                }
                case 2:{
                    if(consoleLibrary.isEmptyMessage(pets))
                        break;
                    consoleLibrary.showPets(pets);
                    break;
                }
                case 3:{
                    if(consoleLibrary.isEmptyMessage(pets))
                        break;
                    System.out.println("Pets list: ");
                    consoleLibrary.showPets(pets);
                    selectedIndex = consoleLibrary.inputInt("Enter number of pet", 1, pets.size())-1;
                    break;
                }
                case 4:{
                    if(consoleLibrary.isEmptyMessage(pets))
                        break;
                    if(consoleLibrary.isSelectedIndex(selectedIndex))
                        break;
                    pets.get(selectedIndex).showInfo();
                    break;
                }
                case 5:{
                    if(consoleLibrary.isEmptyMessage(pets))
                        break;
                    if(consoleLibrary.isSelectedIndex(selectedIndex))
                        break;
                    pets.get(selectedIndex).makeSound();
                    break;
                }
                case 6:{
                    if(consoleLibrary.isEmptyMessage(pets))
                        break;
                    if(consoleLibrary.isSelectedIndex(selectedIndex))
                        break;
                    pets.get(selectedIndex).interact();
                    break;
                }
                case 7:{
                    if(consoleLibrary.isEmptyMessage(pets))
                        break;
                    if(consoleLibrary.isSelectedIndex(selectedIndex))
                        break;
                    pets.get(selectedIndex).sleep();
                    break;
                }
                case 8:{
                    if(consoleLibrary.isEmptyMessage(pets))
                        break;
                    if(consoleLibrary.isSelectedIndex(selectedIndex))
                        break;
                    pets.get(selectedIndex).wakeUp();
                    break;
                }
                case 9:{
                    if(consoleLibrary.isEmptyMessage(pets))
                        break;
                    if(consoleLibrary.isSelectedIndex(selectedIndex))
                        break;
                    pets.get(selectedIndex).celebrateBirthday();
                    break;
                }
                case 10:{
                    if(consoleLibrary.isEmptyMessage(pets))
                        break;
                    if(consoleLibrary.isSelectedIndex(selectedIndex))
                        break;
                    System.out.println("Would you whant? \n1. Increase energy\n2. Decrease energy\n0. Menu");
                    choice = consoleLibrary.inputInt("Enter number: ", 0,2);
                    switch (choice) {
                        case 1:{
                            int min = 0, max = 100-pets.get(selectedIndex).getEnergy();
                            int num = consoleLibrary.inputInt("Enter value("+0+" - " +max+"): ", min, max);
                            pets.get(selectedIndex).increaseEnergy(num);
                            System.out.println(pets.get(selectedIndex).getShortDescription()+ " energy = " + pets.get(selectedIndex).getEnergy());
                            break;
                        }
                        case 2:{
                            int min = 0, max =pets.get(selectedIndex).getEnergy();
                            int num = consoleLibrary.inputInt("Enter value("+min+" - "+max+"): ", min,  max );
                            pets.get(selectedIndex).decreaseEnergy(num);
                            System.out.println(pets.get(selectedIndex).getShortDescription()+ " energy = " + pets.get(selectedIndex).getEnergy());
                            break;
                        }
                        default:
                            break;
                    }
                    break;
                }
                default:
                    System.out.println("You exit from program");
                    consoleLibrary.stopScanner();
                    return;
            }            
        }
        
}
}