
import java.util.Scanner;

public class nextDate {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int day = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();

        int days = 31;

        if (month == 4 || month == 6 || month == 9 || month == 11) {
            days = 30;
        }
        else if (month == 2) {
            if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
                days = 29;
            }
            else {
                days = 28;
            }
        }
        if (day == days) {
            day = 1;
            month++;

            if (month > 12) {
                month = 1;
                year++;
            }
        }
        else {
            day++;
        }

        System.out.printf("Next Date: %02d-%02d-%04d", day, month, year);

        sc.close();
    }
}









// the second aproach is via localDate
    
// import java.time.LocalDate;
// import java.util.Scanner;

// public class calendar {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         int day = sc.nextInt();
//         int month = sc.nextInt();
//         int year = sc.nextInt();

//         LocalDate date = LocalDate.of(year, month, day);

//         LocalDate nextDate = date.plusDays(1);

//         int d = nextDate.getDayOfMonth();
//         int m = nextDate.getMonthValue();
//         int y = nextDate.getYear();

//         System.out.println("Next Date: " + d + "-" + m + "-" + y);

//         sc.close();
//     }
// }

