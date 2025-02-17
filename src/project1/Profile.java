package project1;

/**
 *
 * @author Christian Espinal, Joelany Morales
 */
public class Profile implements Comparable <Profile> {

    private String fname;
    private String lname;
    private Date dob;

    /**
     *
     */
    public Profile(String fname, String lname, Date dob) {
        this.fname = fname;
        this.lname = lname;
        this.dob = dob;
    }

    /**
     *
     */
    public String getfname(){
        return fname;
    }

    /**
     *
     */
    public String getlname(){
        return lname;
    }

    /**
     *
     */
    public Date getDate(){
        return dob;
    }

    /**
     *
     */
    public void setfname(String fname){
       this.fname = fname;
    }

    /**
     *
     */
    public void setlname(String lname){
       this.lname = lname;
    }

    /**
     *
     */
    public void setDate(Date dob){
        this.dob = dob;
    }

    /**
     *
     */
    @Override
    public int compareTo (Profile other){
        return this.lname.compareTo(other.lname);
    }

    /**
     *
     */
    @Override
    public String toString() {
        return  fname + " " + lname + " " + dob;
    }

    /**
     *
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

        testProfile("John", "Doe",  new Date(11, 12, 2012));
        testProfile("John", "Doe",  new Date(14, 11, 2000));
        testProfile("Debbie", "Ryan",  new Date(20, 10, 2001));
        testProfile("Sheryl", "Zmith",  new Date(25, 9, 2003));
        testProfile("Kathy", "Robin",  new Date(20, 8, 2007));
    }

    public static void testProfile(String fname, String lname, Date dob) {

        Profile prof = new Profile (fname, lname, dob);

    }
    

}//end class

