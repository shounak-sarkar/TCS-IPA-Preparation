package IPA_July13;

import java.util.ArrayList;
import java.util.Scanner;

abstract class KYC {
    private String kycId;
    private String identityAndAddressProofType;
    private String identityAndAddressProof;
    private String status;

    public String getKycId() {
        return kycId;
    }
    public void setKycId(String kycId) {
        this.kycId = kycId;
    }
    public String getIdentityAndAddressProofType() {
        return identityAndAddressProofType;
    }
    public void setIdentityAndAddressProofType(String identityAndAddressProofType) {
        this.identityAndAddressProofType = identityAndAddressProofType;
    }
    public String getIdentityAndAddressProof() {
        return identityAndAddressProof;
    }
    public void setIdentityAndAddressProof(String identityAndAddressProof) {
        this.identityAndAddressProof = identityAndAddressProof;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public KYC(String kycId, String identityAndAddressProofType, String identityAndAddressProof, String status) {
        this.kycId = kycId;
        this.identityAndAddressProofType = identityAndAddressProofType;
        this.identityAndAddressProof = identityAndAddressProof;
        this.status = status;
    }
}

class BankAccount extends KYC {
    private String accountId;
    private String accountType;
    private String accountHolderName; // Note: updated to match prompt attribute name
    private String occupation;

    public String getAccountId() {
        return accountId;
    }
    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }
    public String getAccountType() {
        return accountType;
    }
    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
    public String getAccountHolderName() {
        return accountHolderName;
    }
    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }
    public String getOccupation() {
        return occupation;
    }
    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public BankAccount(String kycId, String identityAndAddressProofType, String identityAndAddressProof, String status,
                       String accountId, String accountType, String accountHolderName, String occupation) {
        super(kycId, identityAndAddressProofType, identityAndAddressProof, status);
        this.accountId = accountId;
        this.accountType = accountType;
        this.accountHolderName = accountHolderName;
        this.occupation = occupation;
    }
}

public class Solution {
    public static ArrayList<BankAccount> fetchKYCDefaultersByOccupation(BankAccount[] a, String occupation) {
        ArrayList<BankAccount> ans = new ArrayList<>();
        for (int i = 0; i < a.length; i++) {
            if (a[i].getOccupation().equalsIgnoreCase(occupation) && a[i].getStatus().equalsIgnoreCase("Pending")) {
                ans.add(a[i]);
            }
        }
        if (ans.size() == 0) return null;
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount[] accounts = new BankAccount[4]; // Assuming 4 inputs or adjust as needed

        for (int i = 0; i < accounts.length; i++) {
            String accountId = sc.nextLine();
            String accountType = sc.nextLine();
            String accountHolderName = sc.nextLine();
            String occupation = sc.nextLine();
            String kycId = sc.nextLine();
            String identityAndAddressProofType = sc.nextLine();
            String identityAndAddressProof = sc.nextLine();
            String status = sc.nextLine();

            accounts[i] = new BankAccount(kycId, identityAndAddressProofType, identityAndAddressProof, status,
                                          accountId, accountType, accountHolderName, occupation);
        }

        String searchOccupation = sc.nextLine();
        ArrayList<BankAccount> result = fetchKYCDefaultersByOccupation(accounts, searchOccupation);

        if (result == null) {
            System.out.println("No KYC Defaulters Found");
        } else {
            for (BankAccount acc : result) {
                System.out.println(acc.getAccountId());
                System.out.println(acc.getAccountHolderName());
                System.out.println(acc.getKycId());
                System.out.println(acc.getIdentityAndAddressProofType());
            }
        }
    }
}