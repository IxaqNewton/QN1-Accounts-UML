public class Main {
    public static void main(String[] args) {
        SavingsAccount saving = new SavingsAccount("SAVING001", 1000000, 5);
        CurrentAccount current = new CurrentAccount("CURRENT001", 500000, 20000);
 
        Customer customer = new Customer("Ixaq Newton");
        customer.addAccount(saving);
        customer.addAccount(current);
 
        saving.deposit(20000);
        saving.addInterest();
        saving.withdraw(10000);
 
        current.withdraw(60000); // dips into the overdraft
 
        System.out.println(saving.generateStatement());
        System.out.println(current.generateStatement());
        System.out.println("Total worth: " + customer.totalWorth());
    }
}
