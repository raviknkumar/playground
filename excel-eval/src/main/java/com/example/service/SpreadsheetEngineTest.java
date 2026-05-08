package com.example.service;

// Test class
class SpreadsheetEngineTest {
    public static void main(String[] args) {
        SpreadsheetEngine engine = new SpreadsheetEngine();
        runAllTests(engine);
    }

    private static void runAllTests(SpreadsheetEngine engine) {
        System.out.println("=== Spreadsheet Engine Tests ===\n");

        testBasicFunctionality(engine);
        testDependencyUpdates(engine);
        testCircularReferences(engine);
        testEdgeCases(engine);
        testComplexFormulas(engine);
    }

    private static void testBasicFunctionality(SpreadsheetEngine engine) {
        System.out.println("=== Basic Functionality Tests ===");

        engine.setCellValue("A1", 10);
        engine.setCellValue("A2", 20);
        engine.setCellValue("A3", "=A1+A2");

        System.out.println("A1: " + engine.getCellValue("A1")); // 10
        System.out.println("A2: " + engine.getCellValue("A2")); // 20
        System.out.println("A3 (=A1+A2): " + engine.getCellValue("A3")); // 30
        System.out.println();
    }

    private static void testDependencyUpdates(SpreadsheetEngine engine) {
        System.out.println("=== Dependency Update Tests ===");

        engine.setCellValue("B1", 5);
        engine.setCellValue("B2", "=B1*2");
        engine.setCellValue("B3", "=B1+B2");

        System.out.println("Before update - B2: " + engine.getCellValue("B2")); // 10
        System.out.println("Before update - B3: " + engine.getCellValue("B3")); // 15

        engine.setCellValue("B1", 10);
        System.out.println("After updating B1 to 10:");
        System.out.println("B2: " + engine.getCellValue("B2")); // 20
        System.out.println("B3: " + engine.getCellValue("B3")); // 30
        System.out.println();
    }

    private static void testCircularReferences(SpreadsheetEngine engine) {
        System.out.println("=== Circular Reference Tests ===");

        try {
            engine.setCellValue("C1", "=C2");
            engine.setCellValue("C2", "=C1");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Circular reference correctly detected: " + e.getMessage());
        }
        System.out.println();
    }

    private static void testEdgeCases(SpreadsheetEngine engine) {
        System.out.println("=== Edge Cases ===");

        engine.setCellValue("D1", "hello");
        engine.setCellValue("D2", "=D1+5");
        System.out.println("D2 (=D1+5 where D1='hello'): " + engine.getCellValue("D2"));

        engine.setCellValue("E1", "=F1+10");
        System.out.println("E1 (=F1+10 where F1 is empty): " + engine.getCellValue("E1"));
        System.out.println();
    }

    private static void testComplexFormulas(SpreadsheetEngine engine) {
        System.out.println("=== Complex Formula Tests ===");

        engine.setCellValue("G1", 2);
        engine.setCellValue("G2", 3);
        engine.setCellValue("G3", 4);
        engine.setCellValue("G4", "=G1*G2+G3");

        System.out.println("G4 (=G1*G2+G3): " + engine.getCellValue("G4")); // 2*3+4 = 10
        System.out.println();
    }
}
