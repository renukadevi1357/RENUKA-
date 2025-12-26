public abstract class  Account implements AccountInterface{
        private int depositAmount;
        private int withdrawAmount;
        private  int accountNumber;
        private  String ownerName;
        private int balance;

        public int getdepositAmount(){
            return this.depositAmount;
        }
        public void setdepositAmount(int amount){
            this.depositAmount=amount;
            this.balance=this.balance+depositAmount;
        }
        public int getwithdrawAmount(){
            return this.withdrawAmount;
        }
        public  void setwithdrawAmount(int amount){
            this.withdrawAmount=amount;
            this.balance=this.balance-this.withdrawAmount;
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
        public int getbalance(){
            return this.balance;
        }


    }



