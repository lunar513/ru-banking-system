package project1;

/**
 * Represents a user profile containing first name, last name, and date of birth
 * Provides methods to get and change profile information
 * @author Christian Espinal, Joelany Morales
 */
public class Profile implements Comparable <Profile> {

    private String fname;
    private String lname;
    private Date dob;

    /**
     * Constructs a Profile with the given first name, last name, and date of birth
     * @param fname First name of the profile owner
     * @param lname Last name of the profile owner
     * @param dob   Date of birth of the profile owner
     */
    public Profile(String fname, String lname, Date dob) {
        this.fname = fname;
        this.lname = lname;
        this.dob = dob;
    }

    /**
     * Gets the first name of the profile owner
     * @return first name
     */
    public String getfname(){
        return fname;
    }

    /**
     * Gets the last name of the profile owner
     * @return last name
     */
    public String getlname(){
        return lname;
    }

    /**
     * Gets the date of birth of the profile owner
     * @return Date of birth
     */
    public Date getDate(){
        return dob;
    }

    /**
     * Sets the first name of the profile owner
     * @param fname first name
     */
    public void setfname(String fname){
       this.fname = fname;
    }

    /**
     * Sets the last name of the profile owner
     * @param lname last name
     */
    public void setlname(String lname){
       this.lname = lname;
    }

    /**
     * Sets the date of birth of the profile owner
     * @param dob date of birth
     */
    public void setDate(Date dob){
        this.dob = dob;
    }

    /**
     * Compares this profile with another profile based on last name
     * @param other The profile to compare with
     * @return A -1,0, or  1
     */
    @Override
    public int compareTo (Profile other){
        int lastNameComparison = this.lname.compareToIgnoreCase(other.lname);
        if (lastNameComparison != 0) {
            return lastNameComparison;
        }

        int firstNameComparison = this.fname.compareToIgnoreCase(other.fname);
        if (firstNameComparison != 0) {
            return firstNameComparison;
        }

        return this.dob.compareTo(other.dob);
        //return this.lname.compareToIgnoreCase(other.lname);
    }

    /**
     * Returns a string representation of the profile
     * @return A formatted string with first name, last name, and date of birth
     */
    @Override
    public String toString() {
        return  fname + " " + lname + " " + dob;
    }

    /**
     * Checks if this profile is equal to another object
     * Two profiles are considered equal if they have the same first name,last name, and date of birth
     * @param obj The object to compare with
     * @return true if the profiles are equal, false if not
     */
    @Override
    public boolean equals(Object obj){
        if (obj instanceof Profile) {
            Profile profile = (Profile) obj;
            return this.fname.equalsIgnoreCase(profile.getfname()) &&
                this.lname.equalsIgnoreCase(profile.getlname()) &&
                this.dob.equals(profile.getDate());
        }
        return false;
    }



    public static void main(String[] args) {

//        testProfile("John", "Doe",  new Date(11/12/2012));
//        testProfile("John", "Doe",  new Date(14/11/2000));
//        testProfile("Debbie", "Ryan",  new Date(20/10/2001));
//        testProfile("Sheryl", "Zmith",  new Date(25/9/2003));
//        testProfile("Kathy", "Robin",  new Date(20/8/2007));

        Profile john = new Profile("John", "Doe", new Date("11/12/2003"));
        Profile debbie = new Profile("John", "Doe", new Date("11/11/2002"));
        System.out.println(john.compareTo(debbie));

    }

    

}//end class

