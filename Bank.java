class Bank
{
    public String account_holder;
    private double balance;
    public Bank(String account_holder, double balance)
    {
        this.account_holder = account_holder;
        this.balance = balance;
    }
    //deposit
    public void deposit(double amount)
    {
        if(amount>0)
        {
            balance = balance + amount;
            System.out.println("Deposit amount : " + amount);
        }
        else
        {
            System.out.println("Amount can't be negative");
        }
    }
    //withdrawal
    public void withdrawal(double amount)
    {
        if(amount>0 && amount<= balance)
        {
            balance = balance - amount;
            System.out.println("withdrawal amount : " + amount);
        }
        else if (amount > balance)
        {
            System.out.println("insufficient amount for withdraw please deposit");
        }
        else
        {
            System.out.println("Amount can't be negative");
        }
    }
    //check balance
    public double getbalance()
    {
        return balance;
    }
    //display
    public void displayinfo()
    {
        System.out.println("Account holder : " + account_holder);
        System.out.println("Balance : " + balance);
    }
    // main
    public static void main(String[] args)
    {
        Bank mybank = new Bank("Priya",100000);
        mybank.displayinfo();
        mybank.deposit(10000);
        System.out.println("balance after deposit : " + mybank.getbalance());
        mybank.withdrawal(50000);
        System.out.println("balance after withdrawal : " + mybank.getbalance());
    }
}