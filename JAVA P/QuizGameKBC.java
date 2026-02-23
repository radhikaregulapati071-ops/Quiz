import java.util.Scanner;

public class QuizGameKBC {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- ANSI Color Constants ---
        final String ANSI_RESET = "\u001B[0m";
        final String ANSI_GREEN = "\u001B[32m";
        final String ANSI_RED = "\u001B[31m";
        
        // --- Game Data ---
        String[] questions = {
            "1. What is the capital of India?",
            "2. Which planet is known as the Red Planet?",
            "3. Who wrote 'Romeo and Juliet'?",
            "4. What is the chemical symbol for Water?",
            "5. Which animal is known as the 'Ship of the Desert'?",
            "6. In which year did India gain independence?",
            "7. Which is the largest mammal?",
            "8. How many sides does a hexagon have?",
            "9. Which continent is known as the 'Dark Continent'?",
            "10. Who invented the computer?"
        };

        String[][] options = {
            {"Mumbai", "New Delhi", "Kolkata", "Chennai"},
            {"Venus", "Mars", "Jupiter", "Saturn"},
            {"Charles Dickens", "William Shakespeare", "Mark Twain", "J.K. Rowling"},
            {"O2", "H2", "H2O", "HO"},
            {"Horse", "Elephant", "Camel", "Donkey"},
            {"1945", "1950", "1947", "1952"},
            {"Elephant", "Blue Whale", "Giraffe", "Shark"},
            {"5", "6", "7", "8"},
            {"Asia", "Africa", "Europe", "Australia"},
            {"Charles Babbage", "Alan Turing", "Steve Jobs", "Bill Gates"}
        };

        int[] correct = {2, 2, 2, 3, 3, 3, 2, 2, 2, 1}; // 1-based index
        int[] rewards = {1000, 2000, 3000, 5000, 10000, 20000, 40000, 80000, 160000, 320000};

        // --- Details Page ---
        System.out.println("--- WELCOME TO QUIZ GAME KBC ---");
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter City: ");
        String city = sc.nextLine();

        System.out.println("\nWelcome " + name + " (" + age + ") from " + city + "!");
        System.out.println("Let's start the quiz!\n");

        int totalMoney = 0;
        boolean lifelineAvailable = true;

        // --- Main Quiz Loop ---
        for (int i = 0; i < 10; i++) {
            boolean answered = false;
            
            // Loop until a valid answer (1-4) is given for the current question
            while (!answered) {
                System.out.println("------------------------------------------------");
                System.out.println("Question " + (i + 1) + " (Reward: " + rewards[i] + "):");
                System.out.println(questions[i]);
                System.out.println("1) " + options[i][0]);
                System.out.println("2) " + options[i][1]);
                System.out.println("3) " + options[i][2]);
                System.out.println("4) " + options[i][3]);

                // Show Lifeline option if valid
                if (i < 9 && lifelineAvailable) {
                    System.out.println("5) Lifeline");
                }

                System.out.print("Enter option: ");
                int choice = sc.nextInt();

                // --- Lifeline Logic ---
                if (choice == 5) {
                    if (i == 9) {
                        System.out.println("Error: Lifeline is NOT allowed on the last question!");
                    } else if (!lifelineAvailable) {
                        System.out.println("Error: Lifeline already used!");
                    } else {
                        // Use Lifeline
                        lifelineAvailable = false;
                        System.out.println("\n--- Lifeline Menu ---");
                        System.out.println("1) Audience Poll");
                        System.out.println("2) 50-50");
                        System.out.print("Choose lifeline: ");
                        int lifeChoice = sc.nextInt();

                        if (lifeChoice == 1) {
                            // Audience Poll
                            System.out.println("Audience Poll Results:");
                            for (int k = 1; k <= 4; k++) {
                                if (k == correct[i]) {
                                    System.out.println("Option " + k + ": 70%");
                                } else {
                                    System.out.println("Option " + k + ": 10%");
                                }
                            }
                        } else {
                            // 50-50
                            System.out.println("50-50 Activated. Two options remaining:");
                            int correctIdx = correct[i] - 1;
                            int wrongIdx = (correctIdx + 1) % 4; // pick any wrong one
                            System.out.println((correctIdx + 1) + ") " + options[i][correctIdx]);
                            System.out.println((wrongIdx + 1) + ") " + options[i][wrongIdx]);
                        }
                        System.out.println("-------------------------");
                    }
                    // Loop continues so user can now select 1-4
                }
                // --- Answer Checking ---
                else if (choice >= 1 && choice <= 4) {
                    if (choice == correct[i]) {
                        totalMoney += rewards[i];
                        System.out.println(ANSI_GREEN + "CORRECT" + ANSI_RESET);
                        System.out.println("Total Money Won: " + totalMoney);
                        answered = true; // Breaks while loop, proceeds to next question
                    } else {
                        System.out.println(ANSI_RED + "INCORRECT" + ANSI_RESET);
                        System.out.println("Correct Answer was:Option " + correct[i]);
                        System.out.println("Total Money Won: " + totalMoney);
                        System.out.println("GAME OVER");
                        return; // Ends the program
                    }
                } else {
                    System.out.println("Invalid input. Please choose 1-4.");
                }
            }
        }

        System.out.println("\nCongratulations! You have completed the quiz.");
        System.out.println("Final Prize: " + totalMoney);
        sc.close();
    }
}