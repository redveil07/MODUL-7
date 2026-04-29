import java.util.Scanner;
import java.util.LinkedList;

public class Antrian {
    public static void main(String[] args) {
        LinkedList<String> queue=new LinkedList<>();
        Scanner sc=new Scanner(System.in);
        while (true){
            System.out.println("\nMenu Antrian Pelanggan:");
            System.out.println("1. Tambah Pelanggan");
            System.out.println("2. Layani Pelanggan");
            System.out.println("3. Tampilkan Antrian");
            System.out.println("4. Keluar");
            System.out.print("Pilih (1-4): ");
            try {
                int choice=sc.nextInt();
                sc.nextLine();
                switch(choice){
                    case 1:
                        System.out.print("Masukan Nama Pelanggan: ");
                        String nama=sc.nextLine().trim(); // FIX penting
                        if(nama.equalsIgnoreCase("Budi")) {
                            queue.addFirst(nama);
                            System.out.println(nama+" diprioritaskan di depan.");}
                        else{
                            queue.offer(nama);
                            System.out.println(nama+" ditambahkan ke antrian.");}
                        break;
                    case 2:
                        if(queue.isEmpty()){
                            System.out.println("Antrian kosong.");} 
                        else{
                            String dilayani=queue.poll();
                            System.out.println("Melayani pelanggan : " + dilayani);}
                        break;
                    case 3:
                        if(queue.isEmpty()){
                            System.out.println("Tidak ada antrian");} 
                        else{
                            System.out.println("Antrian Saat Ini: " + queue);
                            System.out.println("Intippppp: " + queue.peek());}
                        break;
                    case 4:
                        System.out.println("Keluar.");
                        sc.close();
                        return;
                    default:
                        throw new Exception();}} 
            catch(Exception womp){
                System.out.println("Invalid input.");
                sc.nextLine();}
        }
    }
}