import java.util.Scanner;


public class MainApplication {
    private static Diary diary ;
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        MainApplication app = new MainApplication();

        String userDisplay = """
                1-> Create diary
                2-> Delete diary
                3-> Check if you already have a Diary
                4-> Exit
                """;

        print(userDisplay);
        int firstUserInput = inputInt("Select an option at a time: ");
        input.nextLine();
        switch (firstUserInput) {
            case 1:
                createDiary(input);
            case 2:
                deleteDiary(input);
            case 3:
                checkDiary();
            case 4: {
                print("Program is Exiting....");
                System.exit(0);
            }
        }
    }

    private static void checkDiary() {
        if(diary == null) {
            print("Diary is empty. ");
        }else {
            print("You username already exists." + diary.getUsername() + "and has" + diary.isEmpty());
        }
    }

    private static void deleteDiary(Scanner input) {
        if(diary == null){
            print("there is no available diary to delete");
            return;
        }
        String pas = input("Enter your password for confirmation: ");
        diary.unlockDiary(pas);
        if(!diary.isLock(pas)) {
            diary = null;
            print("Your diary is deleted successfully");
        }else  {
            print("You have enter incorrect password");
        }
    }

    private static void createDiary(Scanner input) {
        if (diary != null) {
            print("Diary already exists!");
            return;
        }
        String userName = input("Enter username");
        String pass =  input("Enter password");
        diary = new Diary(userName, pass);
        print(userName + "! Your Diary is created!");
    }

    public static void print(String userType){
            System.out.print(userType);
        }

    public static String input(String message){
        System.out.println(message);
        return input.nextLine();
    }

    public static int inputInt(String prompt){
        System.out.print(prompt);
        while (!input.hasNextInt()){
                System.out.println("Input must be a number");
                input.next();
            }
        int unserInput = input.nextInt();
        return unserInput;
        }




}