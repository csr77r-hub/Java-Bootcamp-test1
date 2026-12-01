//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner input = new Scanner(System.in);
    System.out.println("1-...................................");
    System.out.print("Enter number1: ");
    int num1 = input.nextInt();
    System.out.print("Enter number2: ");
    int num2 = input.nextInt();
    System.out.print("Enter number3: ");
    int num3 = input.nextInt();
    if (num1 > num2 && num1 > num3) {
        System.out.println("Largest number is: " + num1);
    } else if (num2 > num1 && num2 > num3) {
        System.out.println("Largest number is: " + num2);
    } else {
        System.out.println("Largest number is: " + num3);
    }

    System.out.println("2-...................................");
    System.out.print("Enter String: ");
    String string1 = input.nextLine();
    String string = input.nextLine();
    System.out.print("Enter number of index: ");
    int number = input.nextInt();
    System.out.println("Char is: " + string.charAt(number));

    System.out.println("3-...................................");
    int count = 0, sum = 0;
    while (count >= 0) {
        System.out.print("Enter number: -1 is exit: ");
        int num4 = input.nextInt();
        if (num4 == -1) {
            break;
        } else {
            sum += num4;
            count++;
        }
    }
    System.out.print("sum= " + sum);

    System.out.println("\n4-...................................");
    int[] numberOE = {10, -21, 30, 31, -25};
    for (int n : numberOE) {
        if (n > 0) {
            System.out.println(n + " is a positive number");
        } else if (n < 0) {
            System.out.println(n + " is a negative number");
        }
    }

    System.out.println("5-...................................");
    String[] word = {"Tuwaiq", "Bootcamp", "Student", "JAVA"};
    for (String w : word) {
        if (w.length() < 5) {
            System.out.print(w);
        }
    }
}
