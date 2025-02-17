package project1;
import java.util.Calendar;

/**
 * Represents a Date with day, month, and year
 * Implements Comparable for date comparison
 * @author Christian Espinal, Joelany Morales
 */
public class Date implements Comparable <Date>{
    private int year;
    private int month;
    private int day;

    /**
     * Constructs a Date object with the given day, month, and year
     * @param day   The day of the month
     * @param month The month
     * @param year  The year
     */
    public Date (int day, int month, int year){
        this.day = day;
        this.month = month;
        this.year = year;
    }

    /**
     * makes a Date object from a string in the format "MM/DD/YYYY"
     * @param date a string representing the date in "MM/DD/YYYY" format
     */
    public Date (String date) {
        String[] splitDate = date.split("/");
        this.month = Integer.parseInt(splitDate[0]);
        this.day = Integer.parseInt(splitDate[1]);
        this.year = Integer.parseInt(splitDate[2]);
    }

    /**
     * Constructs a Date object representing the current date
     */
    public Date() {
        Calendar calendar = Calendar.getInstance();
        this.year = calendar.get(Calendar.YEAR);
        this.month = calendar.get(Calendar.MONTH);
        this.day = calendar.get(Calendar.DATE);
    }

    /**
     * Checks if the current date instance represents a valid calendar date
     * @return true if the date is valid, false if not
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
     * Determines if the given year is a leap year
     * @param year The year to check
     * @return true if the year is a leap year, false if not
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
     * checks if the date represents someone under 18 years old
     * @return true if the person is under 18, false if not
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
     * Checks if the date is today or in the future
     * @return true if the date is today or in the future, false if not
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
     * Compares this Date object with another Date object
     * @param other The Date object to compare to
     * @return A -1 if this date is earlier, 0 if equal, a 1 if later.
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
     * Returns a string representation of the Date object in MM/DD/YYYY format.
     * @return a string representing the date.
     */
    @Override
    public String toString() {
        return String.format("%02d/%02d/%d", month, day, year);
    }

    /**
     * Returns a string of the Date object in MM/DD/YYYY format
     * @return A formatted string representing the date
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

    /**
     * Main method for testing the Date class.
     * @param args
     */
    public static void main(String[] args) {

        Date testDate1 = new Date ("11/19/2012");
        Date testDate2 = new Date ("9/19/2026");
        Date testDate3 = new Date ("13/21/2003"); //invalid month
        Date testDate4 = new Date ("9/48/2002"); //invalid day
        Date testDate5 = new Date ("10/9/2004");
        Date testDate6 = new Date ("-10/9/2004"); //invalid month
        Date testDate7 = new Date ("2/29/2024"); //leap year
        Date testDate8 = new Date ("2/29/2023"); //not leap year

        System.out.println(testDate1.isValid());
        System.out.println(testDate2.isValid());
        System.out.println(testDate3.isValid());
        System.out.println(testDate4.isValid());
        System.out.println(testDate5.isValid());
        System.out.println(testDate6.isValid());
        System.out.println(testDate7.isValid());
        System.out.println(testDate8.isValid());
    }

}//end class


