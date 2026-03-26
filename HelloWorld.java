public class HelloWorld {
    public static void main(String[] args) {
        if (args.length > 0) {
            System.out.print("Hello ");
            String names = "";
            for (String arg : args) {
                names += arg + ", ";
            }
            names = names.substring(0, names.length() - 2);
            System.out.println(names + "!");
        } else {
            System.out.println("Hello, World!");
        }
    }
}
