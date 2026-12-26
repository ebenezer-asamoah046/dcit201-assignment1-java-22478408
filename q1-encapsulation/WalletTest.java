// Name: Asamoah Ebenezer Adjei
// Student ID: 224784808
// Question: 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet w1 = new MoMoWallet("Ebenezer Asamoah", "0542241562", "1543");

        MoMoWallet w2 = new MoMoWallet("Hannah Pascal", "0546236556", "4567");

        try {
            MoMoWallet w3 = new MoMoWallet("Invalid User", "1234567890", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number: " + e.getMessage());
        }

        System.out.println(w1.deposit(400));
        System.out.println(w1.deposit(-60));

        System.out.println(w2.deposit(70));
        System.out.println(w2.deposit(-80));

        System.out.println(w1.withdraw(45, "1543"));
        System.out.println(w2.withdraw(90, "7867"));

        System.out.println(w1.transfer(w2, 60, "1543"));

        System.out.println(w1.withdraw(500, "1543"));
        System.out.println(w2.withdraw(8000, "4567"));

        System.out.println(w1.changePin("1543", "7890"));

        System.out.println(w1.toString());
        System.out.println(w2.toString());
    }
}