 public class Main{
 public static void main(String args[]){
     User user=new User();
     User user1=new User();
     SavingsAccountInterface sa=new SavingsAccount();
     CurrentAccountInterface ca=new CurrentAccount();

     user.setaccountType("Savings");
     user.setownerName("User");
     user.setaccountNumber(1245);
     user.setdepositAmount(50000);
     user.setwithdrawAmount(500);

     user1.setaccountType("Current");
     user1.setownerName("User1");
     user1.setaccountNumber(1245);
     user1.setdepositAmount(50000);
     user1.setwithdrawAmount(500);



     if(user.getaccountType()==("Savings")){
         sa.setaccountNumber(user.getaccountNumber());
         sa.setownerName(user.getownerName());
         sa.setdepositAmount(user.getdepositAmount());
         System.out.println("SAVINGS");
         System.out.println("Deposited:"+ user.getdepositAmount());
         System.out.println("Balance:"+sa.getbalance());
         sa.createfixeddeposit();;
     }
     else if(user1.getaccountType()==("Savings")){
         sa.setaccountNumber(user1.getaccountNumber());
         sa.setownerName(user1.getownerName());
         sa.setdepositAmount(user1.getdepositAmount());
         System.out.println("SAVINGS");
         System.out.println("Deposited:"+ user1.getdepositAmount());
         System.out.println("Balance:"+sa.getbalance());
         sa.createfixeddeposit();;
     }

     if(user1.getaccountType()==("Current")){
         ca.setaccountNumber(user1.getaccountNumber());
         ca.setownerName(user1.getownerName());
         ca.setdepositAmount(user1.getdepositAmount());
         System.out.println("Current");
         System.out.println("Deposited"+ user1.getdepositAmount());
         System.out.println("Balance:"+ca.getbalance());
         ca.overdraft();
     }
     else if (user.getaccountType()==("Current")){
         ca.setaccountNumber(user.getaccountNumber());
         ca.setownerName(user.getownerName());
         ca.setdepositAmount(user.getdepositAmount());
         System.out.println("Current");
         System.out.println("Deposited"+ user1.getdepositAmount());
         System.out.println("Balance:"+ca.getbalance());
         ca.overdraft();
     }






 }
}
