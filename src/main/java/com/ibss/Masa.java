package com.ibss;

import java.util.ArrayList;

/**
 * Masa sınıfı - Restoran masalarını ve sipariş yönetimini temsil eder
 * ÖNEMLİ: ArrayList<SiparisKalemi> kullanarak nesne listesi tutar
 */
public class Masa {
    // ========================================
    // ÖZELLIKLER (Private Fields)
    // ========================================
    private int masaNo;
    private int kapasite;
    private boolean doluMu;
    private ArrayList<SiparisKalemi> siparisler;  // ÖNEMLİ: Nesne listesi!
    private String acilisZamani;

    // ========================================
    // STATIC ÖZELLIKLER
    // ========================================
    private static double toplamCiro = 0;        // Tüm masalardan elde edilen gelir
    private static int doluMasaSayisi = 0;

    // ========================================
    // CONSTRUCTOR
    // ========================================
    /**
     * Masa constructor
     * @param masaNo Masanın numarası
     * @param kapasite Masanın kişi kapasitesi
     */
    public Masa(int masaNo, int kapasite) {
        this.masaNo = masaNo;
        this.kapasite = kapasite;
        this.doluMu = false;
        this.siparisler = new ArrayList<>();  // ArrayList'i initialize et
        this.acilisZamani = "";
    }

    // ========================================
    // GETTER ve SETTER METOTLARI
    // ========================================
    public int getMasaNo() {
        return masaNo;
    }

    public int getKapasite() {
        return kapasite;
    }

    public boolean isDoluMu() {
        return doluMu;
    }

    public String getAcilisZamani() {
        return acilisZamani;
    }

    public void setAcilisZamani(String acilisZamani) {
        this.acilisZamani = acilisZamani;
    }

    public static double getToplamCiro() {
        return toplamCiro;
    }

    public static int getDoluMasaSayisi() {
        return doluMasaSayisi;
    }

    // ========================================
    // MASA İŞLEMLERİ
    // ========================================

    /**
     * Masayı açar (müşteri geldi)
     */
    public void masaAc() {
        if (!doluMu) {
            this.doluMu = true;
            doluMasaSayisi++;
            System.out.println("✓ Masa " + masaNo + " açıldı.");
        } else {
            System.out.println("✗ Masa " + masaNo + " zaten dolu!");
        }
    }

    /**
     * Masaya sipariş ekler
     * @param yemek Sipariş edilecek yemek nesnesi
     * @param adet Sipariş adedi
     * @param not Sipariş notu
     */
    public void siparisEkle(Yemek yemek, int adet, String not) {
        if (!doluMu) {
            System.out.println("✗ Masa " + masaNo + " henüz açılmadı! Önce masayı açın.");
            return;
        }

        if (yemek == null) {
            System.out.println("✗ Geçersiz yemek!");
            return;
        }

        if (!yemek.isStokVarMi()) {
            System.out.println("✗ " + yemek.getYemekAdi() + " stokta yok!");
            return;
        }

        // Yeni SiparisKalemi nesnesi oluştur
        SiparisKalemi yeniKalem = new SiparisKalemi(yemek, adet, not);

        // ArrayList'e ekle
        siparisler.add(yeniKalem);

        System.out.println("✓ Sipariş Eklendi: " + yemek.getYemekAdi() + " x " + adet +
                          (!not.equals("Standart") ? " (Not: " + not + ")" : ""));
    }

    /**
     * Masaya sipariş ekler (not olmadan - method overloading)
     * @param yemek Sipariş edilecek yemek nesnesi
     * @param adet Sipariş adedi
     */
    public void siparisEkle(Yemek yemek, int adet) {
        siparisEkle(yemek, adet, "Standart");
    }

    /**
     * Sipariş iptal eder
     * @param siraNo İptal edilecek siparişin sıra numarası (0'dan başlar)
     */
    public void siparisIptal(int siraNo) {
        if (siparisler.isEmpty()) {
            System.out.println("✗ Masa " + masaNo + "'de sipariş yok!");
            return;
        }

        if (siraNo < 0 || siraNo >= siparisler.size()) {
            System.out.println("✗ Geçersiz sipariş numarası!");
            return;
        }

        // ArrayList'ten sil
        SiparisKalemi iptalEdilen = siparisler.remove(siraNo);
        System.out.println("✓ Sipariş iptal edildi: " + iptalEdilen.getUrun().getYemekAdi());
    }

    // ========================================
    // HESAP İŞLEMLERİ
    // ========================================

    /**
     * Masanın toplam hesabını hesaplar
     * @return Toplam tutar
     */
    public double hesapHesapla() {
        double toplam = 0;

        // ArrayList içindeki tüm SiparisKalemi nesnelerini döngüyle gez
        for (SiparisKalemi kalem : siparisler) {
            toplam += kalem.getKalemTutari();
        }

        return toplam;
    }

    /**
     * Masanın hesabını kapatır (ödeme alınır, masa temizlenir)
     */
    public void hesapKapat() {
        if (!doluMu) {
            System.out.println("✗ Masa " + masaNo + " zaten boş!");
            return;
        }

        if (siparisler.isEmpty()) {
            System.out.println("✗ Masa " + masaNo + "'de sipariş yok!");
            return;
        }

        // Hesap detayını göster
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║           MASA " + masaNo + " - ADİSYON                              ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");

        int sira = 1;
        for (SiparisKalemi kalem : siparisler) {
            System.out.printf("%d. %-30s x %-3d ... %.1f TL%n",
                    sira++,
                    kalem.getUrun().getYemekAdi(),
                    kalem.getAdet(),
                    kalem.getKalemTutari());

            if (!kalem.getNotlar().equals("Standart")) {
                System.out.println("   Not: " + kalem.getNotlar());
            }
        }

        double toplamTutar = hesapHesapla();
        double kdvTutari = toplamTutar * 0.10;
        double kdvDahilTutar = toplamTutar + kdvTutari;

        System.out.println("──────────────────────────────────────────────────────────");
        System.out.printf("ARA TOPLAM          : %45.1f TL%n", toplamTutar);
        System.out.printf("KDV (%%10)           : %45.1f TL%n", kdvTutari);
        System.out.println("══════════════════════════════════════════════════════════");
        System.out.printf("TOPLAM TUTAR        : %45.1f TL%n", kdvDahilTutar);
        System.out.println("══════════════════════════════════════════════════════════");

        // Toplam ciroyu güncelle (KDV dahil)
        toplamCiro += kdvDahilTutar;

        // Masayı temizle
        siparisler.clear();  // ArrayList'i temizle
        doluMu = false;
        doluMasaSayisi--;

        System.out.println("\n✓ Masa " + masaNo + " kapatıldı. Ödeme alındı.");
        System.out.println("══════════════════════════════════════════════════════════\n");
    }

    /**
     * Masanın durumunu ve sipariş listesini gösterir
     */
    public void masaDurumuGoster() {
        System.out.println("\n=== MASA " + masaNo + " DURUMU ===");
        System.out.println("Kapasite: " + kapasite + " kişi");
        System.out.println("Durum: " + (doluMu ? "DOLU" : "BOŞ"));

        if (doluMu && !siparisler.isEmpty()) {
            System.out.println("\nSiparişler:");
            int sira = 1;
            // ArrayList'i foreach ile gez
            for (SiparisKalemi kalem : siparisler) {
                System.out.print(sira++ + ". ");
                kalem.bilgiYazdir();
            }
            System.out.printf("\nToplam: %.1f TL%n", hesapHesapla());
        } else if (doluMu) {
            System.out.println("Henüz sipariş verilmedi.");
        }
        System.out.println();
    }

    // ========================================
    // STATIC METOTLAR
    // ========================================

    /**
     * Genel ciro raporunu gösterir
     */
    public static void genelCiroRaporu() {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║              GÜN SONU CİRO RAPORU                        ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.printf("Toplam Ciro         : %.1f TL%n", toplamCiro);
        System.out.printf("Dolu Masa Sayısı    : %d%n", doluMasaSayisi);
        System.out.println("══════════════════════════════════════════════════════════\n");
    }
}
