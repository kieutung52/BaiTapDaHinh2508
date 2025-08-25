import bai2.Player;

public class App {
    public static void main(String[] args) {
        Player player1 = new Player();

        System.out.println("--- Thong tin ban dau ---");
        player1.InfoPlayer();
        System.out.println();

        // Chuẩn bị skill Shield
        System.out.println("--- Chon Shield skill ---");
        player1.ChangeSkill(1);
        
        // Sử dụng skill Shield
        System.out.println("--- Su dung Shield skill ---");
        player1.Attack();
        player1.InfoPlayer();
        System.out.println();
        
        // Chuẩn bị skill Heal
        System.out.println("--- Chon Heal skill ---");
        player1.ChangeSkill(2);
        
        // Sử dụng skill Heal
        System.out.println("--- Su dung Heal skill ---");
        player1.Attack();
        player1.InfoPlayer();
        System.out.println();
        
        // Chọn skill không hợp lệ
        System.out.println("--- Chon skill khong hop le ---");
        player1.ChangeSkill(3);
        player1.Attack();
        player1.InfoPlayer();
    }
}
