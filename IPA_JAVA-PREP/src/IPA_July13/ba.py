class KYC : 
    def __init__(self , kycid , identityandaddressprooftype , identityandaddressproof ,status):
            self.kycid = kycid
            self.identityandaddressprooftype = identityandaddressprooftype
            self.identityandaddressproof=identityandaddressproof
            self.status = status 




class BankAccount(KYC):
      def __init__(self , kycid , identityandaddressprooftype , identityandaddressproof ,status , accountid , accounttype , accountholdername,occupation):
            super().__init__(kycid , identityandaddressprooftype , identityandaddressproof ,status)
            self.accountid = accountid
            self.accounttype=accounttype
            self.accountholdername=accountholdername
            self.occupation = occupation

class solution :
            def __init__(self):
                  pass
            
            def main(self) : 
                accs = [] 
                for i in range (0,4):
                    kycid = input()
                    identityandaddressprooftype = input()
                    identityandaddressproof=input()
                    status = input()
                    accountid = input() 
                    accounttype = input() 
                    accountholdername = input()
                    occupation = input() 
                    accs.append ( BankAccount(kycid,identityandaddressprooftype,identityandaddressproof,status,accountid,accounttype,accountholdername,occupation))

                occupation = input()
                result = self.fetchKYCDefaultersByOccupation(accs,occupation)

                if result is None : 
                      print("No KYC Defaulters Found")
                else : 
                      for b in result : 
                            print(b.accountid)
                            print(b.accountholdername)
                            print(b.kycid)
                            print(b.identityandaddressprooftype)

            def fetchKYCDefaultersByOccupation(self,b : list , occupation : str ) -> list :
                ans = [] 
                for i in range(len(b)):
                    if (b[i].occupation.lower() == occupation.lower() and b[i].status.lower() == 'pending'):
                          ans.append(b[i])
                if len(ans) == 0 : 
                      return None 
                return ans         


if __name__ == "__main__":
     s = solution()
     s.main()
