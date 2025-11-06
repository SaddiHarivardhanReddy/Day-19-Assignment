package com.codegnan.oopexamples;
import java.util.Scanner;

public class LoanCalculator {
    int loanId;
    String customerName;
    double loanAmount;
    String loanType;

    public LoanCalculator() {
        this(0, "", 0.0, "");
    }

    public LoanCalculator(int loanId, String customerName, double loanAmount, String loanType) {
        this.loanId = loanId;
        this.customerName = customerName;
        this.loanAmount = loanAmount;
        this.loanType = loanType;
    }

    public double calculateTotalPayable() {
        double interestRate = 0.0;
        if (loanType.equalsIgnoreCase("Home")) {
            interestRate = 8;
        } else if (loanType.equalsIgnoreCase("Car")) {
            interestRate = 9;
        } else if (loanType.equalsIgnoreCase("Personal")) {
            interestRate = 11;
        }
        return loanAmount + (loanAmount * interestRate / 100);
    }

    public void displayLoanDetails() {
        System.out.println("Loan Details:");
        System.out.println("Loan ID: " + this.loanId);
        System.out.println("Customer Name: " + this.customerName);
        System.out.println("Loan Amount: " + this.loanAmount);
        System.out.println("Loan Type: " + this.loanType);
        System.out.println("Total Payable: " + this.calculateTotalPayable());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int loanId = sc.nextInt();
        String customerName = sc.next();
        double loanAmount = sc.nextDouble();
        String loanType = sc.next();

        LoanCalculator loan = new LoanCalculator(loanId, customerName, loanAmount, loanType);
        loan.displayLoanDetails();
        sc.close();
    }
}
