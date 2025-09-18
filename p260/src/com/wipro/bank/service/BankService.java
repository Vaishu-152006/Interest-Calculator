package com.wipro.bank.service;
import com.wipro.bank.acc.RDAccount;
import com.wipro.bank.exception.BankValidationException;
public class BankService {
   public boolean ValidateData(float principal, int tenure, int age, String gender) {
        if ((principal >= 500) 
                && (tenure > 0)   
               && (age > 1 && age < 100) 
            && (gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female"))) {

            return true;
        } else {
           try {

                throw new BankValidationException();

            } catch (BankValidationException e) {
               System.out.println(e);  

                return false;
            }}}

    public void calculate(float principal, int tenure, int age, String gender) {

        if (ValidateData(principal, tenure, age, gender)) {
           RDAccount r = new RDAccount(tenure, principal);
            r.setInterest(age, gender);
            float interest = r.calculateInterest();
            float deposits = r.calculateAmountDeposit();
          float maturity = r.calculateMaturityAmount(deposits, interest);
            System.out.println("Total Interest: " + interest);
            System.out.println("Total Deposits: " + deposits);
            System.out.println("Maturity Amount: " + maturity);

        }}}