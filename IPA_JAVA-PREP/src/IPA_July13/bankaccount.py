import sys


class KYC:
    def __init__(self, kycId, identityAndAddressProofType, identityAndAddressProof, status):
        self.kycId = kycId
        self.identityAndAddressProofType = identityAndAddressProofType
        self.identityAndAddressProof = identityAndAddressProof
        self.status = status

    def getKycId(self):
        return self.kycId

    def setKycId(self, kycId):
        self.kycId = kycId

    def getIdentityAndAddressProofType(self):
        return self.identityAndAddressProofType

    def setIdentityAndAddressProofType(self, identityAndAddressProofType):
        self.identityAndAddressProofType = identityAndAddressProofType

    def getIdentityAndAddressProof(self):
        return self.identityAndAddressProof

    def setIdentityAndAddressProof(self, identityAndAddressProof):
        self.identityAndAddressProof = identityAndAddressProof

    def getStatus(self):
        return self.status

    def setStatus(self, status):
        self.status = status


class BankAccount(KYC):  # the parent class 'KYC' goes inside ()  #similar to how extends KYC works 
    def __init__(self, kycId, identityAndAddressProofType, identityAndAddressProof, status,
                 accountId, accountType, accountHolderName, occupation):
        # Call parent constructor (like super() in Java)
        KYC.__init__(self, kycId, identityAndAddressProofType, identityAndAddressProof, status)
        self.accountId = accountId
        self.accountType = accountType
        self.accountHolderName = accountHolderName
        self.occupation = occupation

    def getAccountId(self):
        return self.accountId

    def setAccountId(self, accountId):
        self.accountId = accountId

    def getAccountType(self):
        return self.accountType

    def setAccountType(self, accountType):
        self.accountType = accountType

    def getAccountHolderName(self):
        return self.accountHolderName

    def setAccountHolderName(self, accountHolderName):
        self.accountHolderName = accountHolderName

    def getOccupation(self):
        return self.occupation

    def setOccupation(self, occupation):
        self.occupation = occupation


def fetchKYCDefaultersByOccupation(accounts, occupation):
    ans = []
    for i in range(len(accounts)):
        # equalsIgnoreCase -> .lower() == .lower()
        if accounts[i].getOccupation().lower() == occupation.lower() and \
           accounts[i].getStatus().lower() == "pending":
            ans.append(accounts[i])
    if len(ans) == 0:
        return None
    return ans


def main():
    # Read all input lines first
    lines = sys.stdin.read().splitlines()

    accounts = []
    index = 0

    # Read 4 accounts (8 lines each = 32 lines total)
    for i in range(4):
        accountId = lines[index]; index += 1
        accountType = lines[index]; index += 1
        accountHolderName = lines[index]; index += 1
        occupation = lines[index]; index += 1
        kycId = lines[index]; index += 1
        identityAndAddressProofType = lines[index]; index += 1
        identityAndAddressProof = lines[index]; index += 1
        status = lines[index]; index += 1

        accounts.append(BankAccount(kycId, identityAndAddressProofType, identityAndAddressProof, status,
                                    accountId, accountType, accountHolderName, occupation))

    # Next line is the search occupation
    searchOccupation = lines[index]

    result = fetchKYCDefaultersByOccupation(accounts, searchOccupation)

    if result is None:
        print("No KYC Defaulters Found")
    else:
        for acc in result:
            print(acc.getAccountId())
            print(acc.getAccountHolderName())
            print(acc.getKycId())
            print(acc.getIdentityAndAddressProofType())


if __name__ == "__main__":
    main()