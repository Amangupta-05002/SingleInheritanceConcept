import java.util.Scanner;

class Company {
    void showCompanyInfo(int cId, String cName) {
        System.out.println("\nCompany Id: " + cId + "\nCompany Name: " + cName);
    }
}

class Customer extends Company {
    void showCustomerInfo(int custId, String custName, long custContactNumber) {
        System.out.println("\nCustomer Id: " + custId +
                           "\nCustomer Name: " + custName +
                           "\nCustomer Contact Number: " + custContactNumber);
    }
}

public class SingleInheritanceConcept {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Company Id: ");
        int cId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Company Name: ");
        String cName = sc.nextLine();

       
        System.out.print("Enter Customer Id: ");
        int custId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Customer Name: ");
        String custName = sc.nextLine();
        System.out.print("Enter Customer Contact Number: ");
        long custContactNumber = sc.nextLong();

        
        Customer cust = new Customer();

        
        cust.showCompanyInfo(cId, cName);
        cust.showCustomerInfo(custId, custName, custContactNumber);

        sc.close();
    }
}
