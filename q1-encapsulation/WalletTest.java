// Name: Zechariah Samuel Egyei | ID: 22478942 | Question: 1 (Encapsulation)

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("Kelly Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Joshua Addo", "0209876543", "4321");

        System.out.println("Valid deposit (6000.00): " + wallet1.deposit(6000.0));
        System.out.println("Invalid deposit (-50.00): " + wallet1.deposit(-50.0));
        System.out.println("Invalid deposit (0.00): " + wallet1.deposit(0.0));

        System.out.println("Withdraw with wrong PIN: " + wallet1.withdraw(200.0, "9999"));
        System.out.println("Valid withdraw (1500.00): " + wallet1.withdraw(1500.0, "1234"));

        System.out.println("Transfer 1000.00 to wallet2: " + wallet1.transfer(wallet2, 1000.0, "1234"));
        System.out.println("Withdraw larger than balance (9000.00): " + wallet1.withdraw(9000.0, "1234"));
        System.out.println("Withdraw breaking daily limit (3000.00): " + wallet1.withdraw(3000.0, "1234"));

        System.out.println("Change PIN (wrong old PIN): " + wallet1.changePin("0000", "5678"));
        System.out.println("Change PIN (invalid new PIN): " + wallet1.changePin("1234", "12a4"));
        System.out.println("Change PIN (valid): " + wallet1.changePin("1234", "5678"));

        try {
            MoMoWallet badWallet = new MoMoWallet("Joshua Bad", "1234567890", "1111");
            System.out.println("Unexpectedly created: " + badWallet);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone number: " + e.getMessage());
        }

        System.out.println("\n--- Final Wallets ---");
        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}