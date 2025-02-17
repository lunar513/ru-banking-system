package project1;

/**
 * Represents a user profile containing first name, last name, and date of birth.
 * Provides methods to get and change profile information.
 * @author Christian Espinal, Joelany Morales.
 */
public class Profile implements Comparable <Profile> {

    private String fname;
    private String lname;
    private Date dob;

    /**
     * Constructs a Profile with the given first name, last name, and date of birth.
     * @param fname First name of the profile owner.
     * @param lname Last name of the profile owner.
     * @param dob   Date of birth of the profile owner.
     */
    public Profile(String fname, String lname, Date dob) {
        this.fname = fname;
        this.lname = lname;
        this.dob = dob;
    }

    /**
     * Gets the first name of the profile owner.
     * @return first name.
     */
    public String getfname(){
        return fname;
    }

    /**
     * Gets the last name of the profile owner.
     * @return last name.
     */
    public String getlname(){
        return lname;
    }

    /**
     * Gets the date of birth of the profile owner.
     * @return Date of birth.
     */
    public Date getDate(){
        return dob;
    }

    /**
     * Sets the first name of the profile owner.
     * @param fname first name.
     */
    public void setfname(String fname){
       this.fname = fname;
    }

    /**
     * Sets the last name of the profile owner.
     * @param lname last name.
     */
    public void setlname(String lname){
       this.lname = lname;
    }

    /**
     * Sets the date of birth of the profile owner.
     * @param dob date of birth.
     */
    public void setDate(Date dob){
        this.dob = dob;
    }

    /**
     * Compares this profile with another profile based on last name, first name, and finally date.
     * @param other The profile to compare with.
     * @return A -1,0, or 1.
     */
    @Override
    public int compareTo (Profile other){
        int lastNameComparison = this.lname.compareToIgnoreCase(other.lname);
        if (lastNameComparison < 0) {
            return -1;
        } else if (lastNameComparison > 0) {
            return 1;
        }
        int firstNameComparison = this.fname.compareToIgnoreCase(other.fname);
        if (firstNameComparison < 0) {
            return -1;
        } else if (firstNameComparison > 0) {
            return 1;
        }
        int dobComparison = this.dob.compareTo(other.dob); // Assuming Date class implements Comparable<Date>
        if (dobComparison < 0) {
            return -1;
        } else if (dobComparison > 0) {
            return 1;
        }
        return 0;
    }

    /**
     * Returns a string representation of the profile.
     * @return A formatted string with first name, last name, and date of birth.
     */
    @Override
    public String toString() {
        return  fname + " " + lname + " " + dob;
    }

    /**
     * Checks if this profile is equal to another object.
     * Two profiles are considered equal if they have the same first name,last name, and date of birth.
     * @param obj The object to compare with.
     * @return true if the profiles are equal, false if not.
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
        Profile debbie = new Profile("Debbie", "Ryan", new Date("11/11/2002"));
        Profile john = new Profile("John", "Doe", new Date("11/12/2003"));
        Profile sheryl = new Profile("Sheryl", "Johnson", new Date("10/16/2003"));
        Profile kathy = new Profile("Kathy", "Zmith", new Date("9/12/2003"));
        Profile matthew = new Profile("Matthew", "Parker", new Date("12/23/2002"));
        Profile ashley = new Profile("Ashley", "Arlington", new Date("10/05/2003"));
        Profile gojo = new Profile("Gojo", "Saturo", new Date("12/19/1989"));
        Profile levi = new Profile("Levi", "Ackerman", new Date("12/25/1990"));
        Profile naruto = new Profile("Naruto", "Uzumaki", new Date("10/10/2003"));
        Profile sasuke = new Profile("Sasuke", "Uchiha", new Date("7/23/2003"));
        Profile megumi = new Profile("Megumi", "Fushiguro", new Date("1/05/1955"));
        Profile yuji = new Profile("Yuji", "Itadori", new Date("10/14/1976"));
        Profile christian = new Profile("Christian", "Espinal", new Date("08/12/2003"));
        Profile christian2 = new Profile("Christian", "Espinal", new Date("08/12/2003"));

        System.out.println(john.compareTo(debbie));
        System.out.println(megumi.compareTo(yuji));
        System.out.println(sheryl.compareTo(kathy));
        System.out.println(matthew.compareTo(ashley));
        System.out.println(gojo.compareTo(levi));
        System.out.println(naruto.compareTo(sasuke));
        System.out.println(christian.compareTo(christian2));
    }
}//end class

