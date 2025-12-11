import java.util.Scanner;

public class Task1 {
    Scanner scanner = new Scanner(System.in);

    String name() {
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        return name;
    }

    int age() {
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        if (age > 0) {
            return age;
        } else {
            System.out.println("Invalid age.");
            return 0;
        }
        
    }

    String profession(int age) {
        if (age >= 14) {
            System.out.print("Enter your profession: ");
            scanner.nextLine(); // Consume the newline character
            String profession = scanner.nextLine();
            return profession;
        }
        else {return "Too Young!";}
    }

    void check(int age) {
        if (age > 0 && age <= 1) {
            System.out.println("You are a Infant");
        }
        else if (age > 1 && age <= 5) {
            System.out.println("You are a Toddler");
        }
        else if (age > 5 && age <= 13) {
            System.out.println("You are a Child");
        }
        else if (age > 13 && age <= 19) {
            System.out.println("You are a Teenager/Adolescent");
        }
        else if (age > 19 && age <= 25) {
            System.out.println("You are a Young Adult");
        }
        else if (age > 25 && age <= 39) {
            System.out.println("You are an Adult");
        }
        else if (age > 39 && age <= 50) {
            System.out.println("You are a Middle-Aged Adult");
        }
        else if (age > 50 && age <= 70) {
            System.out.println("You are a Senior Adult");
        }
        else if (age > 70) {
            System.out.println("You are an Elderly");
        }

    }

    

    public static void main(String[] args) {
        Task1 obj = new Task1();
        String name = obj.name();
        int age = obj.age();
        String profession = obj.profession(age);

        
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Profession: " + profession);
        obj.check(age);
    }
}
