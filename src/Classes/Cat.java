package Classes;

import Library.consoleLibrary;

public class Cat extends Pet{
    private int climbSkill;
    public Cat(String name, String favoriteFood, int climbSkill) {
        super(name, "cat", favoriteFood);
        this.climbSkill = consoleLibrary.checkInt(climbSkill, true, true);
    }
    public int getClimbSkill() {
        return climbSkill;
    }
    public void setClimbSkill(int num) {
        if(consoleLibrary.checkInt(num, "Error! Climb skill must be between 0 and 100.", true, true) == -1)
            return;
        this.climbSkill = num;
    }
    public void climb(){
        if(this.isSleeping()){
            System.out.println("The cat is asleep, it can't climb right now");
            return;
        }
        if(this.getEnergy() < 10){
            System.out.println(this.getName() + " is too tired to climb.");
            return;
        }
        System.out.println(this.getName() + " climbs onto the cupboard. Skill: " + climbSkill);
    }

    @Override
    public void showInfo(){
        super.showInfo();
        System.out.println("Climb skill: " + climbSkill);
    }
    @Override
    public void doSpecialAction() {
        climb();
    }
    @Override
    public void makeSound(){
        if(this.isSleeping()){
            System.out.println("The pet is asleep, it can't make sound right now");
              return;
            }
            System.out.println(this.getName() + " meows: Meow-Meow!");
    }
    @Override
    public void interact(){
        System.out.println(this.getName() + " rubs against the user's legs and purrs!");
        decreaseEnergy(5);
        increaseMood(15);
    }
}
