public class CommandLineDemo {
    public static void main(String[] args) {
        if(args.length>0){
            System.out.println("Welcome, " + args[1] + "!");
            
        } else {
            System.out.println("No command line arguments provided.");

        }
    }
}
