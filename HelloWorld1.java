public class HelloWorld1 {

    public static void main(String[] args) {
        String ambiente = args[0];
        if(ambiente.equalsIgnoreCase("DEV")) {
            System.out.println("Executando DEV...");
        }else if(ambiente.equalsIgnoreCase("TEST")){
            System.out.println("Executando teste...");
        }else{
            System.out.println("Executando " + ambiente + "...");
        }
    }
}