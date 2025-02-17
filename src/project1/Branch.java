package project1;

/**
 * Defines a project1.Branch enum that represents different branch locations.
 * Each has a unique branch code, county, and ZIP code
 * @author Christian Espinal, Joelany Morales
 */
public enum Branch {

    EDISON("100", "Middlesex", "08817"),
    BRIDGEWATER("200", "Somerset", "08807"),
    PRINCETON("300", "Mercer", "08542"),
    PISCATAWAY("400", "Middlesex", "08854"),
    WARREN("500", "Somerset", "07057");

    private final String zip;
    private final String branchCode;
    private final String county;

    /**
    * Constructs a project1.Branch enum instance using a given branch code, county, and zip code.
    * @param branchCode The branch code.
    * @param county The county where the branch is located.
    * @param zip The zip code of the branch.
    */
    Branch(String branchCode, String county, String zip){
        this.branchCode = branchCode;
        this.county = county;
        this.zip = zip;
    }

    /**
     * Gets the zip code of the branch.
     * @return The zip code as a String. 
     */
    public String getZip(){
        return zip;
    }

    /**
     * Gets the county code of the branch.
     * @return The county code as a String. 
     */
    public String getCounty(){
        return county;
    }

    /**
     * Gets the branch code of the branch.
     * @return The branch code as a String. 
     */
    public String getBranchCode(){
        return branchCode;
    }
    
    /**
     * A String representation of the project1.Branch enum.
     * @return A formatted String of the branch information. 
     */
    @Override
    public String toString() {
        return "project1.Branch: " + this.name() + " + Code: " + this.branchCode +  " + County: " + this.county +
                " + Zip: " + this.zip;
    }

}//end class