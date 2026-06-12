package Classes;

public class PetTrainer {
    public void workWithPet(Pet pet){
        System.out.println("Trainer work with pet: "+ pet.getName());
        System.out.println("Type of pet: " + pet.getType());
        pet.makeSound();
        pet.interact();
        pet.showInfo();
    }    

    public void introducePet(Pet pet){
        System.out.println(pet.getShortDescription());
    }
}
