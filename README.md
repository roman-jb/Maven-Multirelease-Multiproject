## This is an advanced Maven Multirelease Project sample.

#### How it works:
1. `murelib` Module produces a Multirelease JAR. It has implementations for Java 8 (default), 11, 17 and 21.
2. Modules `Impl11`, `Impl17`, `Impl21` use `murelib`'s JAR as a dependency. Each Module is intended to be compiled with the corresponding Java version.
3. At runtime JVM should select the appropriate version of `murelib`'s implementation, based on the Java version used to run the application.

#### Prerequisites:
Project relies on [Maven Toolchains](https://maven.apache.org/guides/mini/guide-using-toolchains.html) for the `Impl` Modules.
Make sure your `toolchains.xml` has entries for JDK 11, 17 and 21.

#### Testing scenario:
It is recommended to test with `Impl11` as it gives you the most range of JDKs.

You can test by running Maven's `exec:java` Goal (via [Maven Run Configuration](https://www.jetbrains.com/help/idea/run-debug-configuration-maven.html)) and selecting JDKs in the "`Java Options`" section. 

Expected output:
* Version 11 (`/murelib/src/main/java11`) should be used for JDKs 11 to 16. Return value: `JAVA11`
* Version 17 (`/murelib/src/main/java17`) should be used for JDKs 17 to 20. Return value: `JAVA17`
* Version 21 (`/murelib/src/main/java21`) should be used for JDKs 21 and higher. Return value: `JAVA21`

#### TODOs:
* Add an `Impl` for Java 8.
* Add more Methods to `murelib`.