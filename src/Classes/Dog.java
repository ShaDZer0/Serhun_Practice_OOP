package Classes;

import Library.consoleLibrary;

public class Dog extends Pet{
    private int barkVolume;
    public Dog(String name, String favoriteFood, int barkVolume) {
        super(name, "dog", favoriteFood);
        this.barkVolume = consoleLibrary.checkInt(barkVolume, true, true);
    }
    public int getBarkVolume() {
        return barkVolume;
    }
    public void setBarkVolume(int num) {
        if(consoleLibrary.checkInt(num, "Error! Bark volume must be between 0 and 100.", true, true) == -1)
            return;
        this.barkVolume = num;
    }
    public void bark(){
        if(this.isSleeping()){
            System.out.println("The dog is asleep, it can't bark right now");
            return;
        }
        if(this.getEnergy() < 10){
            System.out.println(this.getName() + " is too tired to bark.");
            return;
        }
        System.out.println(this.getName() + " barks with a volume of " + barkVolume + "!");
    }

    @Override
    public void showInfo(){
        super.showInfo();
        System.out.println("Bark volume: " + barkVolume);
    }
    @Override
    public void doSpecialAction() {
        bark();
    }
    @Override
    public void makeSound(){
        if(this.isSleeping()){
            System.out.println("The pet is asleep, it can't make sound right now");
              return;
            }
            System.out.println(this.getName() + " braks: Woof-Woof! Volume: " + barkVolume);
        }
    @Override
    public void interact(){
        System.out.println(this.getName() + " runs happily toward his owner and wags his tail!");
        decreaseEnergy(10);
        increaseMood(15);
    }
}