public class Main {
    public static void main( String args[] ) {
        runTests();
    }

    // all tests assume LxWxH does not overflow int
    public static void runTests() {
        String testName = "standard";
        Stack actual = sort(1, 1, 1, 1);
        Stack expected = Stack.STANDARD;
        assertTrue(testName, actual, expected);

        testName = "special, too wide";
        actual = sort(151, 1, 1, 1);
        expected = Stack.SPECIAL;
        assertTrue(testName, actual, expected);

        testName = "special, too tall";
        actual = sort(1, 151, 1, 1);
        expected = Stack.SPECIAL;
        assertTrue(testName, actual, expected);

        testName = "special, too long";
        actual = sort(1, 1, 151, 1);
        expected = Stack.SPECIAL;
        assertTrue(testName, actual, expected);

        testName = "special, too bulky total volume";
        actual = sort(250, 250, 250, 1);
        expected = Stack.SPECIAL;
        assertTrue(testName, actual, expected);

        testName = "special, too heavy";
        actual = sort(1, 1, 1, 20);
        expected = Stack.SPECIAL;
        assertTrue(testName, actual, expected);

        testName = "rejected, too heavy and too long";
        actual = sort(151, 1, 1, 20);
        expected = Stack.REJECTED;
        assertTrue(testName, actual, expected);

        testName = "rejected, too heavy and too much volume";
        actual = sort(250, 250, 250, 20);
        expected = Stack.REJECTED;
        assertTrue(testName, actual, expected);

        testName = "exception thrown, invalid input";
        try { 
            sort(-1, 1, 1, 20);
        } catch(InvalidInputException e) {
            assertExceptionThrown(testName, e);
        }
    }

    public static void assertTrue(String testName, Stack actual, Stack expected) {
        if (actual != expected) {
            System.out.printf(
                    "FAILED(testName=%s): actual '%s', expected '%s'\n",
                    testName, actual, expected);
        } else {
            System.out.printf(
                    "PASSED(testName=%s)\n",
                    testName);
        }
    }

    public static void assertExceptionThrown(String testName, Exception exception) {
        if (exception instanceof InvalidInputException) {
            System.out.printf("PASSED(testName=%s)\n", testName);
        } else {
            System.out.printf(
                "FAILED(testName=%s): actual '%s', expected '%s'\n",
                testName, exception.getClass().getName(), InvalidInputException.class);

        }
    }

    public static enum Stack {
        STANDARD, SPECIAL, REJECTED;
    }

    public static Stack sort(int width, int height, int length, int mass)
            throws InvalidInputException {
        if (width <= 0 || height <= 0 || length <= 0) {
            throw new InvalidInputException("Invalid dimensions provided");
        }

        boolean bulky = false, heavy = false;

        if (width >= 150 || height >= 150 || length >= 150) {
            bulky = true;
        }

        if (width * height * length > 1_000_000) {
            bulky = true;
        }

        if (mass >= 20) {
            heavy = true;
        }

        if (bulky && heavy) {
            return Stack.REJECTED;
        }
        if (bulky || heavy) {
            return Stack.SPECIAL;
        }
        return Stack.STANDARD;
    }

    static class InvalidInputException extends RuntimeException {
        public InvalidInputException(String message) {
            super(message);
        }
    }
}