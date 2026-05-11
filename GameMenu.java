/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tamagotchi;

import java.util.Scanner;

class Pet {
    protected String name;
    protected int hunger;
    protected int happiness;
    protected int energy;

    public Pet(String name) {
        this.name = name;
        this.hunger = 50;
        this.happiness = 50;
        this.energy = 50;
    }

    public void eat(Food food) {
        hunger -= food.getNutrition();

        if (hunger < 0) {
            hunger = 0;
        }

        happiness += 10;

        if (happiness > 100) {
            happiness = 100;
        }

        System.out.println(name + " makan " + food.getName());
    }

    public void play() {
        happiness += 15;
        energy -= 10;
        hunger += 10;

        if (happiness > 100) {
            happiness = 100;
        }

        if (energy < 0) {
            energy = 0;
        }

        if (hunger > 100) {
            hunger = 100;
        }

        System.out.println(name + " sedang bermain");
    }

    public void sleep() {
        energy += 20;

        if (energy > 100) {
            energy = 100;
        }

        System.out.println(name + " sedang tidur");
    }

    public void showStatus() {
        System.out.println("\n=== STATUS PET ===");
        System.out.println("Nama      : " + name);
        System.out.println("Hunger    : " + hunger);
        System.out.println("Happiness : " + happiness);
        System.out.println("Energy    : " + energy);
    }
}

class Cat extends Pet {

    public Cat(String name) {
        super(name);
    }

    @Override
    public void play() {
        super.play();
        System.out.println(name + " bermain bola benang");
    }
}

class Dog extends Pet {

    public Dog(String name) {
        super(name);
    }

    @Override
    public void play() {
        super.play();
        System.out.println(name + " bermain lempar tangkap");
    }
}

class Bird extends Pet {

    public Bird(String name) {
        super(name);
    }

    @Override
    public void play() {
        super.play();
        System.out.println(name + " terbang berkeliling");
    }
}

class Food {
    private final String name;
    private final int nutrition;

    public Food(String name, int nutrition) {
        this.name = name;
        this.nutrition = nutrition;
    }

    public String getName() {
        return name;
    }

    public int getNutrition() {
        return nutrition;
    }
}

class PetOwner {
    private final String ownerName;
    private final Pet pet;

    public PetOwner(String ownerName, Pet pet) {
        this.ownerName = ownerName;
        this.pet = pet;
    }

    public void feedPet(Food food) {
        System.out.println(ownerName + " memberi makan " + pet.name);
        pet.eat(food);
    }

    public void playWithPet() {
        System.out.println(ownerName + " bermain dengan " + pet.name);
        pet.play();
    }

    public void makePetSleep() {
        System.out.println(ownerName + " menidurkan " + pet.name);
        pet.sleep();
    }

    public void showPetStatus() {
        pet.showStatus();
    }
}

public class GameMenu {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            System.out.println("=================================");
            System.out.println("       GAME TAMAGOTCHI");
            System.out.println("=================================");
            
            System.out.print("Masukkan nama owner : ");
            String ownerName = input.nextLine();
            
            System.out.print("Masukkan nama pet   : ");
            String petName = input.nextLine();
            
            System.out.println("\nPilih jenis pet:");
            System.out.println("1. Cat");
            System.out.println("2. Dog");
            System.out.println("3. Bird");
            System.out.print("Pilihan : ");
            
            int choice = input.nextInt();
            
            Pet pet;
            
            switch (choice) {
                
                case 1 -> pet = new Cat(petName);
                    
                case 2 -> pet = new Dog(petName);
                    
                case 3 -> pet = new Bird(petName);
                    
                default -> {
                    System.out.println("Pilihan tidak tersedia, otomatis memilih Cat");
                    pet = new Cat(petName);
                }
            }
            
            PetOwner owner = new PetOwner(ownerName, pet);
            
            Food food = new Food("Makanan Hewan", 20);
            
            int menu;
            
            do {
                
                System.out.println("\n========== MENU ==========");
                System.out.println("1. Beri Makan");
                System.out.println("2. Ajak Bermain");
                System.out.println("3. Tidurkan");
                System.out.println("4. Lihat Status");
                System.out.println("5. Keluar");
                System.out.print("Pilih menu : ");
                
                menu = input.nextInt();
                
                switch (menu) {
                    
                    case 1 -> owner.feedPet(food);
                    
                    case 2 -> owner.playWithPet();
                    
                    case 3 -> owner.makePetSleep();
                    
                    case 4 -> owner.showPetStatus();
                    
                    case 5 -> System.out.println("Game selesai...");
                    
                    default -> System.out.println("Menu tidak tersedia");
                }
                
            } while (menu != 5);
        }
    }
}
    

