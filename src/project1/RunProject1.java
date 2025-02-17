package project1;

/**
 * Serves as the entry point for executing the project.
 * Initializes and starts the project1.TransactionManager, which handles different transactions commands.
 * @author Christian Espinal, Joelany Morales
 */
public class RunProject1 {
    public static void main(String[] args) {
        new TransactionManager().run();
    }
}

/*
O  checking bridgewater John Adams 2/19/2000 5000
O  savings piscataway  Jane Doe 11/18/2000 400
O  savings piscataway  Tim Dow 11/18/2000 400
O  checking piscataway  Damon Doe 11/19/2001 400
O  savings  princeton   Zach Austin 9/19/2004 600
O  moneymarket  edison   August Doe 2/21/2003 1300
O  checking  warren   Emily Smith 9/19/2002 600


    O  checking piscataway  Damon Doe 11/19/2012 400
    O  savings  princeton   Zach Austin 9/19/2026 600
    O  moneymarket  edison   August Doe 13/21/2003 1300
    O  checking  warren   Emily Smith 9/40/2002 6000
    */
// W 200030432 100