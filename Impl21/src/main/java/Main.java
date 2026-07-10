public class Main {
    public static void main(String[] args) {
        System.out.println("Hello from Impl21!");
        System.out.println("Compiled with Java 21.");
        // Display Java version
        System.out.println("   >>> CURRENT RUNTIME JDK <<<");
        System.out.println("===================================");
        String javaVersion = System.getProperty("java.version");
        System.out.println("Java Version: " + javaVersion);

        // Display Java home path
        String javaHome = System.getProperty("java.home");
        System.out.println("Java Home: " + javaHome);

        // Additional useful information
        System.out.println("Java Vendor: " + System.getProperty("java.vendor"));
        System.out.println("Java Runtime Version: " + System.getProperty("java.runtime.version"));
        System.out.println("Java VM Name: " + System.getProperty("java.vm.name"));
        System.out.println("Java VM Version: " + System.getProperty("java.vm.version"));
        System.out.println("===================================");

        MultireleaseMultimethod mm = new MultireleaseMultimethod();
        String MMResponse = mm.doYourThing();
        System.out.println("The Multirelease Method returned: " + MMResponse);

        if (MMResponse.equals("BASE")) {
            System.out.println( "??? ATTENTION ??? The BASE version of the Multirelease Method was used.");
        }
        else if (Integer.parseInt(MMResponse.substring(4)) <= Integer.parseInt(javaVersion.substring(0, 2))) {
            System.out.println( "SUCCESS! It looks like the correct version of Multirelease Method was used.");
        } else {
            System.out.println( "!!! ERROR !!! Multirelease Method returned an unexpected value: " + MMResponse);
        }
    }
}
