public class User{
    private int depositAmount;
    private int withdrawAmount;
    private int accountNumber;
    private String ownerName;
    private String accountType;

    public int getdepositAmount(){
        return this.depositAmount;
    }
    public void setdepositAmount(int amount){
        this.depositAmount=amount;
    }
    public int getwithdrawAmount(){
        return this.withdrawAmount;
    }
    public  void setwithdrawAmount(int amount){
        this.withdrawAmount=amount;
    }

    public  int getaccountNumber(){
        return this. accountNumber;
    }
    public void setaccountNumber(int num){
        this.accountNumber=num;
    }
    public String getownerName(){
        return this.ownerName;
    }
    public void  setownerName(String name){
        this.ownerName=name;
    }


    public String getaccountType(){
        return this.accountType;
    }
    public void setaccountType(String type){
        this.accountType=type;
    }




}