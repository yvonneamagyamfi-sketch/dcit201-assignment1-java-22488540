// Question 1: Encapsulation(Mobile Money Wallet)
//Yvonne Gyamfi 22488540

public class MomoWallet{
    private String ownerName;
    private String  phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.00;

    MomoWallet(String ownerName, String phoneNumber, String pin){
        this.ownerName = ownerName;

        if(phoneNumber.length() != 10 || phoneNumber.charAt(0) != '0'){
            throw new IllegalArgumentException("Invalid phone number. It must be 10 digits and start with '0'.");
        }
        this.phoneNumber = phoneNumber;

        if(pin.length() != 4){
            throw new IllegalArgumentException("Invalid pin, it must be 4 digits.");
        }
        this.pin = pin;
    }


    public boolean deposit(double amount){
        if(amount <= 0){
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }

        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin){

        if(!this.pin.equals(pin)){
            throw new IllegalArgumentException("Invalid pin.");
        }
        if(amount <= 0 || amount > DAILY_LIMIT || (withdrawnToday + amount) > DAILY_LIMIT || amount > balance){
            throw new IllegalArgumentException("Invalid withdrawal amount.");
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        return true;
    }

    public boolean transfer(MomoWallet to, double amount, String pin){

        if(!this.pin.equals(pin)){
            throw new IllegalArgumentException("Invalid pin.");
        }
        if(amount <= 0 || amount > DAILY_LIMIT || (withdrawnToday + amount) > DAILY_LIMIT || amount > balance){
            throw new IllegalArgumentException("Invalid transfer amount.");
        }

        withdraw(amount, pin);
        to.deposit(amount);
        transactionCount++;

        return true;
    }

    public boolean changePin(String oldPin, String newPin){
        if(!this.pin.equals(oldPin)){
            throw new IllegalArgumentException("Invalid old pin.");
        }
        if(newPin.length() != 4){
            throw new IllegalArgumentException("Invalid new pin, it must be 4 digits. ");
        }
        this.pin = newPin;

        return true;
    }

    public String getOwnerName(){
        return ownerName;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    public double getBalance(){
        return balance;
    }

    public double getTransactionCount(){
        return transactionCount;
    }

    public String getMaskedPhoneNumber(){
        return "0" + "*******" + phoneNumber.substring(8);
    }


    @Override
    public String toString(){
        return ownerName + " (" + getMaskedPhoneNumber() + ") - Balance: GHS " + balance;
    }

}