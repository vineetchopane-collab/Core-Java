package PrintStackTrace;

public class PrintName {

    public static void main(String[] args) {

        System.out.println("Main() Started");

        try {
            printCharacter1By1("Vineet Chopane");
        }
        
        catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("main() ended");
    }

    public static void printCharacter1By1(String name) throws InterruptedException {

        for (int i = 0; i < name.length(); i++) {

            System.out.println(name.charAt(i));

            Thread.sleep(500);
        }
    }
}