import java.util.*;

abstract class KuantumNesnesi {
    String ID;
    private double stabilite;
    int TehlikeSeviyesi;

    public double getStabilite() {
        return stabilite;
    }

    public void setStabilite(double v) {
        if (v > 100) stabilite = 100;
        else if (v < 0) stabilite = 0;
        else stabilite = v;
    }

    public abstract void AnalizEt() throws KuantumCokusuException;

    public String DurumBilgisi() {
        return ID + " | Stabilite: " + stabilite;
    }

    public void StabiliteKontrol() throws KuantumCokusuException {
        if (stabilite <= 0)
            throw new KuantumCokusuException(ID + " patladı!");
    }
}

interface IKritik {
    void AcilDurumSogutmasi();
}

class VeriPaketi extends KuantumNesnesi {
    public void AnalizEt() throws KuantumCokusuException {
        setStabilite(getStabilite() - 5);
        System.out.println("Veri içeriği okundu.");
        StabiliteKontrol();
    }
}

class KaranlikMadde extends KuantumNesnesi implements IKritik {
    public void AnalizEt() throws KuantumCokusuException {
        setStabilite(getStabilite() - 15);
        System.out.println("Karanlık madde analiz edildi.");
        StabiliteKontrol();
    }

    public void AcilDurumSogutmasi() {
        setStabilite(getStabilite() + 50);
    }
}

class AntiMadde extends KuantumNesnesi implements IKritik {
    public void AnalizEt() throws KuantumCokusuException {
        setStabilite(getStabilite() - 25);
        System.out.println("Evrenin dokusu titriyor...");
        StabiliteKontrol();
    }

    public void AcilDurumSogutmasi() {
        setStabilite(getStabilite() + 50);
    }
}

class KuantumCokusuException extends Exception {
    public KuantumCokusuException(String msg) {
        super(msg);
    }
}

public class KuantumKaos {
    static int[] hazirIDler = {11, 22, 33, 44, 55, 66, 77, 88, 99};
    static int idIndex = 0;

    public static String YeniID() {
        String id = String.valueOf(hazirIDler[idIndex]);
        idIndex++;
        return id;
    }

    public static void main(String[] args) {
        ArrayList<KuantumNesnesi> envanter = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        try {
            while (true) {
                System.out.println("\n1. Yeni Nesne Ekle");
                System.out.println("2. Listele");
                System.out.println("3. Analiz Et");
                System.out.println("4. Soğutma");
                System.out.println("5. Çıkış");

                String sec = sc.nextLine();

                if (sec.equals("1")) {
                    int t = rnd.nextInt(3);
                    KuantumNesnesi n;

                    if (t == 0) n = new VeriPaketi();
                    else if (t == 1) n = new KaranlikMadde();
                    else n = new AntiMadde();

                    n.ID = YeniID();
                    n.setStabilite(100);

                    envanter.add(n);
                    System.out.println(n.ID + " eklendi.");
                }
                else if (sec.equals("2")) {
                    for (KuantumNesnesi x : envanter)
                        System.out.println(x.DurumBilgisi());
                }
                else if (sec.equals("3")) {
                    System.out.print("ID: ");
                    String id = sc.nextLine();

                    for (KuantumNesnesi x : envanter)
                        if (x.ID.equals(id))
                            x.AnalizEt();
                }
                else if (sec.equals("4")) {
                    System.out.print("ID: ");
                    String id = sc.nextLine();

                    for (KuantumNesnesi x : envanter)
                        if (x.ID.equals(id)) {
                            if (x instanceof IKritik)
                                ((IKritik)x).AcilDurumSogutmasi();
                            else
                                System.out.println("Bu nesne soğutulamaz!");
                        }
                }
                else if (sec.equals("5")) break;
            }
        } catch (KuantumCokusuException ex) {
            System.out.println("SİSTEM ÇÖKTÜ! TAHLİYE BAŞLATILIYOR...");
            System.out.println(ex.getMessage());
        }
    }
}
