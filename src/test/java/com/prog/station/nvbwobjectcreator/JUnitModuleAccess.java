package com.prog.station.nvbwobjectcreator;

/**
 * Lets the tests run in IntelliJ as well as in Maven.
 *
 * <p>IntelliJ patches the test classes into the application module and puts JUnit on the module
 * path. The application module does not declare {@code requires org.junit.jupiter.api} (it must
 * not depend on JUnit), so the tests could not call {@code Assertions}. A module may add a read
 * edge to itself at runtime, which is done here before the first test runs. Under Maven Surefire
 * the tests run on the class path, the module is unnamed and nothing needs to be done.
 *
 * <p>For the same reason the test classes and methods are public: JUnit may then access them
 * because the package is exported by module-info.java.
 */
public final class JUnitModuleAccess {
  private JUnitModuleAccess() {}

  public static void ensureReadable() {
    Module self = JUnitModuleAccess.class.getModule();
    if (!self.isNamed()) {
      return;
    }
    ModuleLayer.boot().findModule("org.junit.jupiter.api").ifPresent(self::addReads);
  }
}
