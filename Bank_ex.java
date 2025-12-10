<<<<<<< HEAD

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String msg) {
        super(msg);
    }
}

public class Bank_ex {

    private double balance;

    public Bank_ex(double bal) {
        this.balance = bal;
    }

    public double withdraw(double w) throws InsufficientFundsException {
        if (this.balance == w) {
            throw new InsufficientFundsException("Withdrawalreduces balance to zero,not allowed!");
        } else if (this.balance < w) {
            throw new InsufficientFundsException("Insufficient Balance! Current balance: " + this.balance);
        } else {
            this.balance = this.balance - w;
            System.out.println(" remaining balance: " + this.balance);
        }
        return this.balance;
    }

    public static void main(String[] args) {
        Bank_ex b = new Bank_ex(3255.7664);
        Bank_ex b1 = new Bank_ex(3000.00);

        System.out.println("Attempting to withdraw the full balance (3000.00) from b1:");
        try {
            b1.withdraw(3000.00); // throw exception
        } catch (InsufficientFundsException e) {
            System.out.println("Exception occurred: " + e.getMessage());
        }

        System.out.println("\nAttempting to withdraw 4543.00 from b (balance: 3255.7664):");
        try {
            b.withdraw(4543); // should throw exception
        } catch (InsufficientFundsException e) {
            System.out.println("Exception occurred: " + e.getMessage());
        }
    }
}


 
=======

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String msg) {
        super(msg);
    }
}

public class Bank_ex {

    private double balance;

    public Bank_ex(double bal) {
        this.balance = bal;
    }

    public double withdraw(double w) throws InsufficientFundsException {
        if (this.balance == w) {
            throw new InsufficientFundsException("Withdrawalreduces balance to zero,not allowed!");
        } else if (this.balance < w) {
            throw new InsufficientFundsException("Insufficient Balance! Current balance: " + this.balance);
        } else {
            this.balance = this.balance - w;
            System.out.println(" remaining balance: " + this.balance);
        }
        return this.balance;
    }

    public static void main(String[] args) {
        Bank_ex b = new Bank_ex(3255.7664);
        Bank_ex b1 = new Bank_ex(3000.00);

        System.out.println("Attempting to withdraw the full balance (3000.00) from b1:");
        try {
            b1.withdraw(3000.00); // throw exception
        } catch (InsufficientFundsException e) {
            System.out.println("Exception occurred: " + e.getMessage());
        }

        System.out.println("\nAttempting to withdraw 4543.00 from b (balance: 3255.7664):");
        try {
            b.withdraw(4543); // should throw exception
        } catch (InsufficientFundsException e) {
            System.out.println("Exception occurred: " + e.getMessage());
        }
    }
}


 
>>>>>>> 48387427009687f41af35bd67c8795df08732d0f
