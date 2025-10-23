import java.util.ArrayList;
import java.util.Objects;

public class task2 {

    public static abstract class Integer {
        public abstract ArrayList<Character> add(ArrayList<Character> other);
        public abstract ArrayList<Character> subtract(ArrayList<Character> other);
        public abstract ArrayList<Character> multiply(ArrayList<Character> other);
    }

    public static class Binary extends Integer {
        private ArrayList<Character> data;

        public Binary(ArrayList<Character> data) {
            for (char c : data) {
                if (c != '0' && c != '1') {
                    throw new IllegalArgumentException("Invalid binary digit: " + c);
                }
            }
            this.data = new ArrayList<>(data);
        }

        private String toBinaryString() {
            StringBuilder sb = new StringBuilder();
            for (char c : data) sb.append(c);
            return sb.toString();
        }

        private static ArrayList<Character> fromBinaryString(String s) {
            ArrayList<Character> list = new ArrayList<>();
            for (char c : s.toCharArray()) {
                list.add(c);
            }
            return list;
        }

        @Override
        public ArrayList<Character> add(ArrayList<Character> other) {
            for (char c : other) {
                if (c != '0' && c != '1') {
                    throw new IllegalArgumentException("Invalid binary digit: " + c);
                }
            }
            String num1 = toBinaryString();
            String num2 = String.valueOf(new StringBuilder().appendCodePoint(0).delete(0, 1)); // dummy
            // Перетворюємо other на рядок
            StringBuilder sb2 = new StringBuilder();
            for (char c : other) sb2.append(c);
            String num2Str = sb2.toString();

            int a = java.lang.Integer.parseInt(num1, 2);
            int b = java.lang.Integer.parseInt(num2Str, 2);
            String result = java.lang.Integer.toBinaryString(a + b);
            return fromBinaryString(result);
        }

        @Override
        public ArrayList<Character> subtract(ArrayList<Character> other) {
            for (char c : other) {
                if (c != '0' && c != '1') {
                    throw new IllegalArgumentException("Invalid binary digit: " + c);
                }
            }
            StringBuilder sb2 = new StringBuilder();
            for (char c : other) sb2.append(c);
            String num2Str = sb2.toString();

            int a = java.lang.Integer.parseInt(toBinaryString(), 2);
            int b = java.lang.Integer.parseInt(num2Str, 2);
            int res = a - b;
            if (res < 0) {
                throw new ArithmeticException("Result is negative");
            }
            return fromBinaryString(java.lang.Integer.toBinaryString(res));
        }

        @Override
        public ArrayList<Character> multiply(ArrayList<Character> other) {
            for (char c : other) {
                if (c != '0' && c != '1') {
                    throw new IllegalArgumentException("Invalid binary digit: " + c);
                }
            }
            StringBuilder sb2 = new StringBuilder();
            for (char c : other) sb2.append(c);
            String num2Str = sb2.toString();

            int a = java.lang.Integer.parseInt(toBinaryString(), 2);
            int b = java.lang.Integer.parseInt(num2Str, 2);
            return fromBinaryString(java.lang.Integer.toBinaryString(a * b));
        }

        @Override
        public String toString() {
            return toBinaryString();
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Binary binary = (Binary) o;
            return Objects.equals(data, binary.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }
    }

    public static class Heximal extends Integer {
        private ArrayList<Character> data;
        private static final String VALID = "0123456789ABCDEFabcdef";

        public Heximal(ArrayList<Character> data) {
            for (char c : data) {
                if (VALID.indexOf(c) == -1) {
                    throw new IllegalArgumentException("Invalid hex digit: " + c);
                }
            }
            this.data = new ArrayList<>(data);
        }

        private String toHexString() {
            StringBuilder sb = new StringBuilder();
            for (char c : data) sb.append(c);
            return sb.toString().toUpperCase();
        }

        private static ArrayList<Character> fromHexString(String s) {
            ArrayList<Character> list = new ArrayList<>();
            for (char c : s.toUpperCase().toCharArray()) {
                list.add(c);
            }
            return list;
        }

        @Override
        public ArrayList<Character> add(ArrayList<Character> other) {
            for (char c : other) {
                if (VALID.indexOf(c) == -1) {
                    throw new IllegalArgumentException("Invalid hex digit: " + c);
                }
            }
            StringBuilder sb2 = new StringBuilder();
            for (char c : other) sb2.append(c);
            String num2Str = sb2.toString().toUpperCase();

            int a = java.lang.Integer.parseInt(toHexString(), 16);
            int b = java.lang.Integer.parseInt(num2Str, 16);
            return fromHexString(java.lang.Integer.toHexString(a + b));
        }

        @Override
        public ArrayList<Character> subtract(ArrayList<Character> other) {
            for (char c : other) {
                if (VALID.indexOf(c) == -1) {
                    throw new IllegalArgumentException("Invalid hex digit: " + c);
                }
            }
            StringBuilder sb2 = new StringBuilder();
            for (char c : other) sb2.append(c);
            String num2Str = sb2.toString().toUpperCase();

            int a = java.lang.Integer.parseInt(toHexString(), 16);
            int b = java.lang.Integer.parseInt(num2Str, 16);
            int res = a - b;
            if (res < 0) {
                throw new ArithmeticException("Result is negative");
            }
            return fromHexString(java.lang.Integer.toHexString(res));
        }

        @Override
        public ArrayList<Character> multiply(ArrayList<Character> other) {
            for (char c : other) {
                if (VALID.indexOf(c) == -1) {
                    throw new IllegalArgumentException("Invalid hex digit: " + c);
                }
            }
            StringBuilder sb2 = new StringBuilder();
            for (char c : other) sb2.append(c);
            String num2Str = sb2.toString().toUpperCase();

            int a = java.lang.Integer.parseInt(toHexString(), 16);
            int b = java.lang.Integer.parseInt(num2Str, 16);
            return fromHexString(java.lang.Integer.toHexString(a * b));
        }

        @Override
        public String toString() {
            return toHexString();
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Heximal heximal = (Heximal) o;
            return Objects.equals(data, heximal.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }
    }

    // ✅ Приклад використання (єдиний зовнішній код)
    public static void task2() {
        // Binary
        ArrayList<Character> b1 = new ArrayList<>();
        b1.add('1'); b1.add('0'); b1.add('1'); // 5
        ArrayList<Character> b2 = new ArrayList<>();
        b2.add('1'); b2.add('1');             // 3

        Binary bin = new Binary(b1);
        System.out.println("Binary: " + bin); // 101
        System.out.println("5 + 3 = " + new Binary(bin.add(b2))); // 1000

        // Heximal
        ArrayList<Character> h1 = new ArrayList<>();
        h1.add('A'); // 10
        ArrayList<Character> h2 = new ArrayList<>();
        h2.add('6'); // 6

        Heximal hex = new Heximal(h1);
        System.out.println("Heximal: " + hex); // A
        System.out.println("A + 6 = " + new Heximal(hex.add(h2))); // 10

        // equals
        Heximal h3 = new Heximal(new ArrayList<>(java.util.Arrays.asList('1', '0')));
        Heximal h4 = new Heximal(new ArrayList<>(java.util.Arrays.asList('1', '0')));
        System.out.println("h3 == h4? " + h3.equals(h4)); // true
    }
}