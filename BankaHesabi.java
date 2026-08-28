import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankaHesabi {

    private String hesapNumarasi;
    private String adSoyad;
    private double bakiye;
    private List<String> islemGecmisi;

    public BankaHesabi(String hesapNumarasi, String adSoyad) {
        this.hesapNumarasi = hesapNumarasi;
        this.adSoyad = adSoyad;
        this.bakiye = 0.0;
        this.islemGecmisi = new ArrayList<>();
        islemGecmisi.add("Hesap oluşturuldu. Başlangıç Bakiyesi: 0.0 TL");
    }

    public String getHesapNumarasi() {
        return hesapNumarasi;
    }

    public String getAdSoyad() {
        return adSoyad;
    }

    public double getBakiye() {
        return bakiye;
    }

    public void paraYatira(double miktar) {
        if (miktar > 0) {
            bakiye += miktar;
            islemGecmisi.add("Para Yatırma: +" + miktar + " TL | Güncel Bakiye: " + bakiye + " TL");
            System.out.println("Başarıyla " + miktar + " TL yatırıldı.");
        } else {
            System.out.println("Geçersiz miktar! Yatırılacak tutar 0'dan büyük olmalıdır.");
        }
    }

    public void paraCek(double miktar) {
        if (miktar <= 0) {
            System.out.println("Geçersiz miktar! Çekilecek tutar 0'dan büyük olmalıdır.");
        } else if (miktar > bakiye) {
            System.out.println("Yetersiz bakiye! Mevcut Bakiyeniz: " + bakiye + " TL");
        } else {
            bakiye -= miktar;
            islemGecmisi.add("Para Çekme: -" + miktar + " TL | Güncel Bakiye: " + bakiye + " TL");
            System.out.println("Başarıyla " + miktar + " TL çekildi.");
        }
    }

    public void islemGecmisiniGoster() {
        System.out.println("\n--- GEÇMİŞ İŞLEM DÖKÜMÜ ---");
        for (String islem : islemGecmisi) {
            System.out.println("- " + islem);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<BankaHesabi> hesaplar = new ArrayList<>();
        BankaHesabi aktifHesap = null;

        while (true) {
            System.out.println("\n=================================");
            System.out.println("   BANKA CÜZDAN YÖNETİM SİSTEMİ  ");
            System.out.println("=================================");
            if (aktifHesap != null) {
                System.out.println(
                        "Aktif Hesap: " + aktifHesap.getAdSoyad() + " (" + aktifHesap.getHesapNumarasi() + ")");
                System.out.println("Bakiye: " + aktifHesap.getBakiye() + " TL");
                System.out.println("---------------------------------");
            }
            System.out.println("1. Yeni Hesap Aç");
            System.out.println("2. Hesaba Giriş Yap");
            System.out.println("3. Para Yatır");
            System.out.println("4. Para Çek");
            System.out.println("5. Geçmiş İşlem Dökümünü Gör");
            System.out.println("6. Hesaptan Çıkış Yap");
            System.out.println("0. Sistemden Çıkış");
            System.out.print("Seçiminiz: ");

            int secim = scanner.nextInt();
            scanner.nextLine();

            switch (secim) {
                case 1:
                    System.out.print("Hesap Numarası Girin: ");
                    String no = scanner.nextLine();
                    System.out.print("Ad Soyad Girin: ");
                    String isim = scanner.nextLine();

                    boolean varMi = false;
                    for (BankaHesabi h : hesaplar) {
                        if (h.getHesapNumarasi().equals(no)) {
                            varMi = true;
                            break;
                        }
                    }

                    if (varMi) {
                        System.out.println("Bu hesap numarası zaten kullanılıyor!");
                    } else {
                        BankaHesabi yeniHesap = new BankaHesabi(no, isim);
                        hesaplar.add(yeniHesap);
                        aktifHesap = yeniHesap;
                        System.out.println("Hesap başarıyla oluşturuldu ve giriş yapıldı.");
                    }
                    break;

                case 2:
                    System.out.print("Giriş Yapılacak Hesap Numarası: ");
                    String girisNo = scanner.nextLine();
                    BankaHesabi bulunancHesap = null;

                    for (BankaHesabi h : hesaplar) {
                        if (h.getHesapNumarasi().equals(girisNo)) {
                            bulunancHesap = h;
                            break;
                        }
                    }

                    if (bulunancHesap != null) {
                        aktifHesap = bulunancHesap;
                        System.out.println("Hesaba başarıyla giriş yapıldı.");
                    } else {
                        System.out.println("Hesap bulunamadı!");
                    }
                    break;

                case 3:
                    if (aktifHesap == null) {
                        System.out.println("Önce bir hesaba giriş yapmalı veya yeni hesap açmalısınız!");
                    } else {
                        System.out.print("Yatırılacak Tutar: ");
                        double yatirilacak = scanner.nextDouble();
                        aktifHesap.paraYatira(yatirilacak);
                    }
                    break;

                case 4:
                    if (aktifHesap == null) {
                        System.out.println("Önce bir hesaba giriş yapmalı veya yeni hesap açmalısınız!");
                    } else {
                        System.out.print("Çekilecek Tutar: ");
                        double cekilecek = scanner.nextDouble();
                        aktifHesap.paraCek(cekilecek);
                    }
                    break;

                case 5:
                    if (aktifHesap == null) {
                        System.out.println("Önce bir hesaba giriş yapmalı veya yeni hesap açmalısınız!");
                    } else {
                        aktifHesap.islemGecmisiniGoster();
                    }
                    break;

                case 6:
                    if (aktifHesap != null) {
                        aktifHesap = null;
                        System.out.println("Hesaptan çıkış yapıldı.");
                    } else {
                        System.out.println("Zaten açık bir hesap yok.");
                    }
                    break;

                case 0:
                    System.out.println("Sistemden çıkılıyor. İyi günler!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Geçersiz seçim! Lütfen tekrar deneyin.");
            }
        }
    }
}