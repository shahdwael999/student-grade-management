import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[][] arr = new int[5][3];
        String[] name1 = new String[5];

        for (int i = 0; i < 5; i++) {
            System.out.println("Enter student name:");
            name1[i] = scan.nextLine();

            for (int j = 0; j < 3; j++) {
                System.out.println("Enter student grade:");
                arr[i][j] = scan.nextInt();
                while (arr[i][j] < 0 || arr[i][j] > 100) {
                    System.out.println("Invalid grade. Enter again:");
                    arr[i][j] = scan.nextInt();
                }

            }
            scan.nextLine();
        }
        for (int i = 0; i < 5; i++) {
            System.out.println("Student: " + name1[i]);
            for (int j = 0; j < 3; j++) {
                System.out.print(arr[i][j] + "   ");

            }


        }
int choice;
        do {
             choice = scan.nextInt();
            switch (choice) {

                case 1:
                    for (int i = 0; i < 5; i++) {
                        System.out.println(name1[i]);
                    }
                    break;

                case 2:
                    for (int i = 0; i < 5; i++) {
                        for (int j = 0; j < 3; j++) {
                            System.out.print(arr[i][j]);
                        }
                    }
                    break;

                case 3:

                    for (int i = 0; i < 5; i++) {
                        String name = scan.nextLine();
                        if (name1[i].equals(name)) {
                            System.out.println("Student found: " + name1[i]);
                        }
                    }
                    break;

                case 4:
                    int count = 0;

                    for (int i = 0; i < 5; i++) {
                        int total = 0;

                        for (int j = 0; j < 3; j++) {
                            total += arr[i][j];
                        }

                        if (total / 3.0 >= 50) {
                            count++;
                        }
                    }

                    System.out.println("Number of passed students: " + count);
                    break;

                case 0:
                    System.out.println("EXIT");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }  while (choice != 0) ;
        }
    }

