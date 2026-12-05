class BankAccount{
    private int balance = 30000;

    public int getBalance() {
        return balance;
    }
}

 class maain {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        System.out.println( account.getBalance());
    }
}