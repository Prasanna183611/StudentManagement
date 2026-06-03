package Util;

import java.util.Scanner;

public class EnumSelector {

    private static Scanner scanner = new Scanner(System.in);

    public static <T extends Enum<T>> T selectEnum(
            Class<T> enumClass,
            String title) {

        while (true) {

            System.out.println();
            System.out.println(title);

            T[] values = enumClass.getEnumConstants();

            for (int i = 0; i < values.length; i++) {

                System.out.println(
                        (i + 1) + ". " + values[i]
                );
            }

            System.out.print("Choose option: ");

            try {

                int option = scanner.nextInt();
                scanner.nextLine();

                if (option >= 1 &&
                        option <= values.length) {

                    return values[option - 1];
                }

                System.out.println("Invalid option.");

            } catch (Exception ex) {

                System.out.println(
                        "Please enter a valid number."
                );

                scanner.nextLine();
            }
        }
    }
}
