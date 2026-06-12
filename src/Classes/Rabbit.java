package Classes;

import Library.consoleLibrary;

public class Rabbit extends Pet{
    private int jumpPower;
    public Rabbit(String name, String favoriteFood, int jumpPower) {
        super(name, "rabbit", favoriteFood);
        this.jumpPower = consoleLibrary.checkInt(jumpPower, true, true);
    }
    public int getJumpPower() {
        return jumpPower;
    }
    public void setJumpPower(int num) {
        if(consoleLibrary.checkInt(num, "Error! Jump power must be between 0 and 100.", true, true) == -1)
            return;
        this.jumpPower = num;
    }

    public void jump(){
        if(this.isSleeping()){
            System.out.println("The rabbit is asleep, it can't jump right now");
            return;
        }
        if(this.getEnergy() < 10){
            System.out.println(this.getName() + " is too tired to jump.");
            return;
        }
        System.out.println(this.getName() + " jumps on " + jumpPower + " cm high!");
    }

    @Override
    public void showInfo(){
        super.showInfo();
        System.out.println("Jump power: " + jumpPower);
    }
    @Override
    public void doSpecialAction() {
        jump();
    }
    @Override
    public void makeSound(){
        if(this.isSleeping()){
            System.out.println("The pet is asleep, it can't make sound right now");
              return;
            }
            System.out.println(this.getName() + " makes a soft thumping sound!");
    }
    @Override
    public void interact(){
        System.out.println(this.getName() + " hops around the user and nibbles on their shoes!");
        decreaseEnergy(5);
        increaseMood(10);
    }
}
