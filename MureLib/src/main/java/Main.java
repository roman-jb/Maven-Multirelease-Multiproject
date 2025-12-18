public class Main {
    public static void main(String[] args) {
        System.out.println("Multi-Release JAR Demo");
        System.out.println("======================");
        System.out.println("Runtime Java Version: " + System.getProperty("java.version"));
        System.out.println();

        MultireleaseMultimethod mm = new MultireleaseMultimethod();
        mm.doYourThing();
    }
}
