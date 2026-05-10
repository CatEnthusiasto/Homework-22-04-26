void main() {

    System.out.println("\n--Task 1--");

    for (int i = 1; i <= 10; i++) {
        System.out.println(i);
    }

    System.out.println("\n--Task 2--");

    for (int i = 10; i > 0; i--) {
        System.out.println(i);
    }

    System.out.println("\n--Task 3--");

    for (int i = 0; i < 17; i += 2) {
        System.out.println(i);
    }

    System.out.println("\n--Task 4--");

    for (int i = 10; i >= -10; i--) {
        System.out.println(i);
    }

    System.out.println("\n--Task 5--");

    for (int i = 1904; i <= 2096 ; i += 4) {
        System.out.println(i + " год является високосным");
    }

    System.out.println("\n--Task 6--");

    for (int i = 7; i <= 98 ; i += 7) {
        System.out.println(i);
    }

    System.out.println("\n--Task 7--");

    for (int i = 1; i <= 512 ; i *= 2) {
        System.out.println(i);
    }

    System.out.println("\n--Task 8--");

    int total = 0;
    short savings = 29000;

    for (int i = 1; i <= 12 ; i++) {
        total += savings;
        System.out.println("Месяц " + i + ", сумма накоплений равна " + total + " рублей");
    }

    System.out.println("\n--Task 9--");

    float bankPercent = 1.01f;
    float bankTotal = 0;

    for (int i = 1; i <= 12 ; i++) {
        bankTotal = (bankTotal + savings) * bankPercent;
        System.out.println("Месяц " + i + ", сумма накоплений равна " + bankTotal + " рублей");
    }

    System.out.println("\n--Task 10--");

    byte two = 2;

    for (int i = 1; i <= 10 ; i++) {
        System.out.println(two + " * " + i + " = " + two*i);
    }
}
