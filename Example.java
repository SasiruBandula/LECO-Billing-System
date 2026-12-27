import java.util.Scanner;
class Example {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=============================================================");
        System.out.println("|                  LECO APP - MAIN MENU                     |");
        System.out.println("=============================================================");
        System.out.println();
        System.out.println("    [1] Add LECO Account");
        System.out.println("    [2] Bill Calculation");
        System.out.println();
        System.out.println("Enter an option to continue > ");

        int option = input.nextInt();

        switch (option) {

            case 1:

                System.out.println();
                System.out.println("=======================================================");
                System.out.println("|                 ADD LECO ACCOUNT                    |");
                System.out.println("=======================================================");

                System.out.println();
                System.out.println("   [1] Domestic - No Solar (Normal Meter)");
                System.out.println("   [2] Domestic - With Solar (Net Metering / Net Plus)");

                System.out.println();
                System.out.println("Select Account Type > ");

                int option2 = input.nextInt();

                String accountType;

                if (option2 == 1) {
                    accountType = "Domestic - No Solar (Normal Meter)";
                } 
                else if (option2 == 2) {
                    accountType = "Domestic - With Solar (Net Metering / Net Plus)";
                } 
                else {
                    System.out.println("Invalid Account Type!");
                    break;
                }

                input.nextLine();

                System.out.println("Input Account Number - ");
                String number = input.nextLine();

                System.out.println("Input Customer Name  - ");
                String name = input.nextLine();

                System.out.println("Input NIC Number     - ");
                String nic = input.nextLine();

                System.out.println("Input Meter Number   - ");
                String meter = input.nextLine();

                System.out.println();
                System.out.println("--------------- ACCOUNT CREATED ------------------");

                System.out.println("Account Number : " + number);
                System.out.println("Customer Name  : " + name);
                System.out.println("NIC Number     : " + nic);
                System.out.println("Meter Number   : " + meter);
                System.out.println("Account Type   : " + accountType);

                System.out.println();
                System.out.println("Your LECO account has been created successfully!");

                break;


            case 2:

                System.out.println();
                System.out.println("=======================================================");
                System.out.println("|              LECO BILL CALCULATION                  |");
                System.out.println("=======================================================");

                System.out.println();

                input.nextLine();

                System.out.println("Input Customer Name - ");
                String customer = input.nextLine();

                System.out.println("Input Total Units   - ");
                int totalUnits = input.nextInt();

                if (totalUnits < 0) {
                    System.out.println("Invalid Unit Amount!");
                    break;
                }

                double energyCharge = 0;
                double fixedCharge = 0;

                if (totalUnits <= 30) {

                    energyCharge = totalUnits * 4.00;
                    fixedCharge = 100;

                } 
                else if (totalUnits <= 60) {

                    energyCharge = (30 * 4.00)
                                 + ((totalUnits - 30) * 6.00);

                    fixedCharge = 150;

                } 
                else {

                    energyCharge = (30 * 4.00)
                                 + (30 * 6.00)
                                 + ((totalUnits - 60) * 10.00);

                    fixedCharge = 200;

                }

                double totalBill = energyCharge + fixedCharge;

                System.out.println();
                System.out.println("=======================================================");
                System.out.println("|                    CUSTOMER BILL                    |");
                System.out.println("=======================================================");

                System.out.println("Customer Name  : " + customer);
                System.out.println("Total Units    : " + totalUnits);

                System.out.println("-----------------------------------------------");

                System.out.println("Energy Charge  : Rs. " + energyCharge);
                System.out.println("Fixed Charge   : Rs. " + fixedCharge);

                System.out.println("-----------------------------------------------");

                System.out.println("Total Bill     : Rs. " + totalBill);

                System.out.println();
                System.out.println("Thank you for using LECO!");

                break;


            default:

                System.out.println("Invalid Option! Please try again.");

                break;

        }

        input.close();

    }
}