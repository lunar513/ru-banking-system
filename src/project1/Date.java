package project1;
import java.util.Calendar;

/**
 *
 * @author Christian Espinal, Joelany Morales
 */
public class Date implements Comparable <Date>{
    private int year;
    private int month;
    private int day;

    /**
     *
     */
    public Date (int day, int month, int year){
        this.day = day;
        this.month = month;
        this.year = year;
    }

    /**
     *
     */
    public Date (String date) {
        String[] splitDate = date.split("/");
        this.month = Integer.parseInt(splitDate[0]);
        this.day = Integer.parseInt(splitDate[1]);
        this.year = Integer.parseInt(splitDate[2]);
    }

    /**
     *
     */
    public Date() {
        Calendar calendar = Calendar.getInstance();
        this.year = calendar.get(Calendar.YEAR);
        this.month = calendar.get(Calendar.MONTH);
        this.day = calendar.get(Calendar.DATE);
    }

    /**
     *
     */
    public boolean isValid() {
        // Months with 31 days
        int[] daysInMonth = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        // Check if the month is valid
        if (month < 1 || month > 12) {
            return false;
        }

        // Adjust for leap year in February
        if (month == 2 && isLeapYear(year)) {
            daysInMonth[2] = 29;
        }

        // Check if the day is within valid range
        return day >= 1 && day <= daysInMonth[month];
    }

    /**
     *
     */
    private boolean isLeapYear(int year) {
        if (year % Constants.QUADRENNIAL == 0) {
            if (year % Constants.CENTENNIAL == 0) {
                return year % Constants.QUARTERCENTENNIAL == 0;
            }
            return true;
        }
        return false;
    }

    /**
     *
     */
    public boolean isUnder18() {
        Calendar todaysDate = Calendar.getInstance();
        int currentYear = todaysDate.get(Calendar.YEAR);
        int currentMonth = todaysDate.get(Calendar.MONTH) + 1; 
        int currentDay = todaysDate.get(Calendar.DATE);

        int age = currentYear - this.year;

        if (this.month > currentMonth || (this.month == currentMonth && this.day > currentDay)) {
            age --;
        }

        if (age < 18) {
            return true;
        }

        return false;
    }

    /**
     *
     */
    public boolean isTodayOrFuture() {
        Calendar todaysDate = Calendar.getInstance();
        int currentYear = todaysDate.get(Calendar.YEAR);
        int currentMonth = todaysDate.get(Calendar.MONTH) + 1;
        int currentDay = todaysDate.get(Calendar.DATE);

        if (this.year > currentYear) {
            return true;
        } else if (this.year == currentYear) {
            if (this.month > currentMonth) {
                return true;
            } else if (this.month == currentMonth && this.day > currentDay) {
                return true;
            }
        }
        return false;
    }

    /**
     *
     */
    @Override
    public int compareTo (Date other){
        if (this.year != other.year)
            return this.year - other.year;
        if (this.month != other.month)
            return this.month - other.month;
        return this.day - other.day;
    }

    /**
     *
     */
    @Override
    public String toString() {
        return String.format("%02d/%02d/%d", month, day, year);
    }

    /**
     *
     */
    @Override
    public boolean equals (Object obj){
        if (this == obj)
            return true;
        if (!(obj instanceof Date))
            return false;
        Date other = (Date) obj;
            return this.year == other.year && this.month == other.month && this.day == other.day;
    }

    /*
    O  checking piscataway  Damon Doe 11/19/2012 400
    O  savings  princeton   Zach Austin 9/19/2026 600
    O  moneymarket  edison   August Doe 13/21/2003 1300
    O  checking  warren   Emily Smith 9/40/2002 600
    */

    public static void main(String[] args) {

        Date[] testDates = {
                new Date(19, 11, 2012), // not 18 but a valid calender date
                new Date(18, 9, 2026),  // future date
                new Date(21, 13, 2003), // month doesn't exist
                new Date(40, 8, 2002),  // day doesn't exist
                new Date(29, 2, 2024),  // leap year
                new Date(29, 2, 2023),  // not a leap year
        };

        System.out.println("Testing isValid() method:\n");
        for (Date d : testDates) {
            if (d.isValid()){
                System.out.println(d.month + "/" + d.day + "/" + d.year + " valid");
            }
            else {
                System.out.println( d.month + "/" + d.day + "/" + d.year + " not valid" );
            }
        }
    }


}//end class


