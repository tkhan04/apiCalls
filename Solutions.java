class Bank {

    long[] bal;
    
    public Bank(long[] balance) {
        this.bal = balance;
    }
    
    public boolean transfer(int account1, int account2, long money) {
        if(bal[account1] >= money){
            bal[account1] -= money;
            bal[account2] += money;
            return true;
        }
        else{
            return false;
        }
    }
    
    // public boolean deposit(int account, long money) {
        
    // }
    
    // public boolean withdraw(int account, long money) {
        
    // }
}

/**
 * Your Bank object will be instantiated and called as such:
 * Bank obj = new Bank(balance);
 * boolean param_1 = obj.transfer(account1,account2,money);
 * boolean param_2 = obj.deposit(account,money);
 * boolean param_3 = obj.withdraw(account,money);
 */