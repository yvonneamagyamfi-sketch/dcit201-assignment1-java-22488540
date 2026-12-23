

public class WalletTest {
    public static void main(String[] args) {

        MomoWallet wallet1 = new MomoWallet("Ahmed Saidu", "0543210987", "1234");
        MomoWallet wallet2 = new MomoWallet("Mon Ami", "0543210988","4321");

        // Test deposit
        wallet1.deposit(1000);
        System.out.println("Wallet 1 balance after deposit: " + wallet1.getBalance());

        // Test withdraw
        wallet1.withdraw(500, "1234");
        System.out.println("Wallet 1 balance after withdrawal: " + wallet1.getBalance());

        // Test transfer
        wallet1.transfer(wallet2, 200, "1234");
        System.out.println("Wallet 1 balance after transfer: " + wallet1.getBalance());
        System.out.println("Wallet 2 balance after receiving transfer: " + wallet2.getBalance());

        // Test change pin
        wallet1.changePin("1234", "4321");
        System.out.println("Wallet 1 pin changed successfully.");
    }
}
