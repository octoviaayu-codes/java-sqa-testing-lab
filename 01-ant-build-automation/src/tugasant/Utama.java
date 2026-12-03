package tugasant;

public class Utama {
    public static void main(String[] args) {
        Matematika mtk = new Matematika();
        int hasilLuas = mtk.hitungLuas(25, 10);
        
        System.out.println("=== Tugas Apache Ant 2 File ===");
        System.out.println("Luas persegi panjang adalah: " + hasilLuas);
    }
}

