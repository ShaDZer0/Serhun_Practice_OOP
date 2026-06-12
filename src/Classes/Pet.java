package Classes;

import Library.consoleLibrary;

public class Pet{
    private String name;
        private String type;
        private int age;
        private boolean isSleeping;
        private int energy;
        private int hunger;
        private int mood;
        private String favoriteFood;
      
        public Pet(String name, String type, String favoriteFood){
            this.name = consoleLibrary.checkString(name, true, false) != null ? consoleLibrary.checkString(name, true, false) : "Unknown";
            this.type = consoleLibrary.checkString(type, true, false) != null ? consoleLibrary.checkString(type, true, false) : "Unknown";
            this.favoriteFood = consoleLibrary.checkString(favoriteFood, true, false) != null ? consoleLibrary.checkString(favoriteFood, true, false) : "Unknown"   ;
            this.age = 0;
            this.isSleeping = false;
            this.energy = 70;
            this.hunger = 30;
            this.mood = 50;
        }
        public void sleep(){
            if(!this.isSleeping){
                this.isSleeping = true;
                this.energy=consoleLibrary.checkInt(energy+20, true,true);
                this.mood =consoleLibrary.checkInt(mood+5, true, true);
                System.out.println("The pet is now sleep");
                System.out.println("Pet's energy is now " + this.energy);
                System.out.println("Pet's mood is now " + this.mood);
            }
            else
                System.out.println("The pet is already sleep");
        }
        public void wakeUp(){
            if(this.isSleeping){
                this.isSleeping = false;
                this.hunger = consoleLibrary.checkInt(hunger+10, true,true);
                System.out.println("The pet woke up");
                System.out.println("Pet's hunger is now " + this.hunger);
            }
            else
                System.out.println("The pet isn't asleep");
        }
        public void eat(String food){
            int num = 0;
            if(this.isSleeping){
                System.out.println("The pet is asleep, he can't eat right now");
                return;
            }
            System.out.println("You fed the pet with " + food);
            if(food.equalsIgnoreCase(favoriteFood)){
                num = 15;
                System.out.println("This is the pet's favorite food! Mood increased by 15");
            }
            else{
                num = 5;
                System.out.println("This is not the pet's favorite food! Mood increased by 5");
            }
            this.mood = consoleLibrary.checkInt(mood+num, true, true);
            this.hunger = consoleLibrary.checkInt(hunger-20, true,true);                
            System.out.println("Pet's mood is now " + this.mood);
            System.out.println("Pet's hunger is now " + this.hunger);
        }
        public void play(int minutes){
            if(this.isSleeping){
                System.out.println("The pet is asleep, he can't play right now");
                return;
            }
            if(minutes <= 0){
                System.out.println("Error! Minutes must be greater than 0");
                return;
            }
            if(this.energy < 20){
                System.out.println("The pet is tired, he can't play right now");
                return;
            }
            this.energy = consoleLibrary.checkInt(energy-(minutes/2), true, true);
            this.hunger = consoleLibrary.checkInt(hunger+(minutes/3), true, true);
            this.mood = consoleLibrary.checkInt(mood+(minutes/2), true, true);
            System.out.println("You played with the pet for " + minutes + " minutes");
            System.out.println("Pet's energy is now " + this.energy);
            System.out.println("Pet's hunger is now " + this.hunger);
            System.out.println("Pet's mood is now " + this.mood);
        }
        public void celebrateBirthday(){
            this.age++;
            this.mood = consoleLibrary.checkInt(mood+10, true, true);
            this.energy=consoleLibrary.checkInt(energy-5, true, true);
            System.out.println("Happy birthday! The pet is now " + this.age + " years old");
            System.out.println("Pet's mood is now " + this.mood);
            System.out.println("Pet's energy is now " + this.energy);
        }
        public String getStatus(){
            if(hunger > 80)
                return "very hungry";
            if(energy<20)
                return "tired";
            if(mood > 70)
                return "happy";
            if(mood < 30)
                return "sad";
            return "in good condition";
        }
        public void checkStatus(){
            System.out.println(name +" now: " + getStatus());
        }
        public void showInfo(){
            System.out.println("Pet's info: ");
            consoleLibrary.showSeparator("-");
            System.out.println(String.format("Name: %s\nType: %s\nAge:%d", name, type,age));
            System.out.println("Sleep status: " + (isSleeping ? "is sleep" : "isn't sleep"));
            System.out.println(String.format("Energy: %d\nHunger: %d\nMood: %d\nFavorite food: %s\nStatus now: %s", energy, hunger, mood, favoriteFood, getStatus()));
        }
        public String getShortDescription(){
            return getName()+ " - digital pet of the type " + getType();
        }

        public void passDay(){
            this.hunger = consoleLibrary.checkInt(hunger+20, true,true);
            if(this.hunger > 80) System.out.println("The pet is very hungry, his hunger is "+ this.hunger + ". Please feed him.");
            this.energy = consoleLibrary.checkInt(energy-10, true, true);
            if(this.energy < 20) System.out.println("The pet is tired, his energy is "+ this.energy + ". Please let him sleep.");
            this.mood = consoleLibrary.checkInt(mood-10, true, true);
            if(this.mood < 30) System.out.println("The pet is sad, his mood is "+ this.mood + ". Please play with him.");
        }

        public String getName() {
            return name;
        }
        public void setName(String name) {
            if(consoleLibrary.checkString(name, true, false) != null) {
                this.name = name;
            }
            else {
                System.out.println("Error! Name cannot be empty.");
            }
        }
        public String getType() {
            return type;
        }
        public int getAge() {
            return age;
        }
        public void setAge(int age) {
            if(age < 0 || age < this.age){
                System.out.println("Error! Age must be >= 0 and >= current age");
                return;
            }
            this.age = age;
        }
        public boolean isSleeping() {
            return isSleeping;
        }
        public int getEnergy() {
            return energy;
        }
        public int getHunger() {
            return hunger;
        }
        public int getMood() {
            return mood;
        }
        public String getFavoriteFood() {
            return favoriteFood;
        }
        public void setFavoriteFood(String favoriteFood) {
            if(consoleLibrary.checkString(favoriteFood, true, false) != null) {
                this.favoriteFood = favoriteFood;
            }
            else {
                System.out.println("Error! Favorite food cannot be empty.");
            }
        }

        public void doSpecialAction(){     
        }
        public void makeSound(){
            if(this.isSleeping){
                System.out.println("The pet is asleep, it can't make sound right now");
                return;
            }
            System.out.println(this.getName() + " makes a unknown sound!");
        }
        public void interact(){
            System.out.println(this.getName() + " react calmly to user!");
        }

        private int increase(int amount, int num){
            if(num <= 0 || num >= 100){
                System.out.println("Error! Amount must be greater than 0 and less than 100");
                return amount;
            }
            return consoleLibrary.checkInt(amount+num, true, true);
        }
        public void increaseEnergy(int amount){
            this.energy = increase(energy, amount);
        }
        public void increaseHunger(int amount){
            this.hunger = increase(hunger, amount);
        }
        public void increaseMood(int amount){
            this.mood = increase(mood, amount);
        }

        private int decrease(int amount, int num){
            if(num <= 0 || num >= 100){
                System.out.println("Error! Amount must be greater than 0 and less than 100");
                return amount;
            }
            return consoleLibrary.checkInt(amount-num, true, true);
        }
        public void decreaseEnergy(int amount){
            this.energy = decrease(energy, amount);
        }
        public void decreaseHunger(int amount){
            this.hunger = decrease(hunger, amount);
        }
        public void decreaseMood(int amount){
            this.mood = decrease(mood, amount);
        }
}
