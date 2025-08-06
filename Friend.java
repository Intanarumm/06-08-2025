//Object Class
public class Friend {
    //Property Class
    String nama;
    int usia;
    String cita2;
    String hobi;

    //constructor
    public Friend(String n, int u, String c, String h) {
        nama = n;
        usia = u;
        cita2 = c;
        hobi = h;
    }

    public void print() {
        System.out.println("Nama : " + nama);
        System.out.println("Usia : " + usia);
        System.out.println("Cita-cita : " + cita2);
        System.out.println("Hobi : " + hobi);
    }

    
}
