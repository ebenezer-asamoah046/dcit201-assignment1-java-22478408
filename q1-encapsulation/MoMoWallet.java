// Name: Asamoah Ebenezer Adjei
// Student ID: 224784808
// Question: 1

public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        this.ownerName = ownerName;
        this.balance = 0;
        if (phoneNumber == null || pin == null || !phoneNumber.matches("0[0-9]{9}") || !pin.matches("[0-9]{4}")) {
            throw new IllegalArgumentException("Invalid details");
        }

        this.phoneNumber = phoneNumber;
        this.pin = pin;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        } else {
            this.balance += amount;
            transactionCount++;
            return true;
        }
    }

    public boolean withdraw(double amount, String pin) {
        if (amount <= 0 || amount > balance || !this.pin.equals(pin) || (withdrawnToday + amount > DAILY_LIMIT)) {
            return false;
        } else {
            this.balance -= amount;
            transactionCount++;
            withdrawnToday += amount;
            return true;
        }
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this || amount <= 0 || amount > balance
                || !this.pin.equals(pin) || withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        } else {
            if (this.withdraw(amount, pin) == true) {
                to.deposit(amount);

            } else {
                System.out.println("Transfer cannot be completed");
                return false;
            }
            return true;
        }
    }

    public boolean changePin(String oldPin, String newPin) {
        if (newPin == null || oldPin == null || !this.pin.equals(oldPin) || !newPin.matches("[0-9]{4}")) {
            return false;
        }
        this.pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return getPhoneNumber().substring(0, 3) + "****" + getPhoneNumber().substring(7);
    }

    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", getOwnerName(), getMaskedPhone(), getBalance());
    }

}
