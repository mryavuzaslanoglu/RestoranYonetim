package com.ibss;

import java.util.ArrayList;

/**
 * Yemek sınıfı - Restoran menüsündeki yemekleri temsil eder
 * Her yemek otomatik artan bir kod ile oluşturulur
 */
public class Yemek {
    // ========================================
    // ÖZELLIKLER (Private Fields)
    // ========================================
    private int yemekKodu;           // Otomatik artan ID
    private String yemekAdi;
    private double fiyat;
    private String kategori;         // "Çorba", "Ana Yemek", "Tatlı", "İçecek"
    private boolean stokVarMi;

    // ========================================
    // STATIC ÖZELLIKLER
    // ========================================
    private static int toplamYemekSayisi = 0;
    private static ArrayList<Yemek> menudekiYemekler = new ArrayList<>();

    // ========================================
    // SABİT (Final)
    // ========================================
    private static final double KDV_ORANI = 0.10;  // %10 KDV

    // ========================================
    // CONSTRUCTOR
    // ========================================
    /**
     * Yemek constructor - Otomatik ID oluşturur ve menüye ekler
     * @param yemekAdi Yemeğin adı
     * @param fiyat Yemeğin fiyatı
     * @param kategori Yemeğin kategorisi
     */
    public Yemek(String yemekAdi, double fiyat, String kategori) {
        toplamYemekSayisi++;                    // Sayacı artır
        this.yemekKodu = toplamYemekSayisi;     // Otomatik kod ata
        this.yemekAdi = yemekAdi;
        this.fiyat = fiyat < 0 ? 0 : fiyat;     // Negatif kontrolü
        this.kategori = kategori;
        this.stokVarMi = true;                  // Varsayılan true
        menudekiYemekler.add(this);             // Menüye ekle
    }

    // ========================================
    // GETTER ve SETTER METOTLARI
    // ========================================
    public int getYemekKodu() {
        return yemekKodu;
    }

    public String getYemekAdi() {
        return yemekAdi;
    }

    public void setYemekAdi(String yemekAdi) {
        this.yemekAdi = yemekAdi;
    }

    public double getFiyat() {
        return fiyat;
    }

    public void setFiyat(double fiyat) {
        this.fiyat = fiyat < 0 ? 0 : fiyat;  // Negatif ise 0 ata
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public boolean isStokVarMi() {
        return stokVarMi;
    }

    public void setStokVarMi(boolean stokVarMi) {
        this.stokVarMi = stokVarMi;
    }

    public static int getToplamYemekSayisi() {
        return toplamYemekSayisi;
    }

    // ========================================
    // NESNE METOTLARI
    // ========================================

    /**
     * Yemeğin fiyatını günceller
     * @param yeniFiyat Yeni fiyat değeri
     */
    public void fiyatGuncelle(double yeniFiyat) {
        this.fiyat = yeniFiyat < 0 ? 0 : yeniFiyat;
        System.out.println(yemekAdi + " fiyatı güncellendi: " + this.fiyat + " TL");
    }

    /**
     * Stok durumunu değiştirir (true ise false, false ise true yapar)
     */
    public void stokDurumuDegistir() {
        this.stokVarMi = !this.stokVarMi;
        System.out.println(yemekAdi + " stok durumu: " +
                          (stokVarMi ? "Stokta Var" : "Stokta Yok"));
    }

    /**
     * KDV dahil fiyatı hesaplar
     * @return KDV eklenmiş fiyat
     */
    public double kdvliFiyatHesapla() {
        return fiyat + (fiyat * KDV_ORANI);
    }

    /**
     * Yemek bilgilerini ekrana yazdırır
     */
    public void bilgiGoster() {
        System.out.printf("[%d] %s - %.1f TL (KDV Dahil: %.1f TL) - %s - Stok: %s%n",
                yemekKodu, yemekAdi, fiyat, kdvliFiyatHesapla(), kategori,
                stokVarMi ? "Var" : "Yok");
    }

    // ========================================
    // STATIC METOTLAR
    // ========================================

    /**
     * Yemek koduna göre yemek arar
     * @param yemekKodu Aranacak yemek kodu
     * @return Bulunan Yemek nesnesi veya null
     */
    public static Yemek yemekAra(int yemekKodu) {
        for (Yemek yemek : menudekiYemekler) {
            if (yemek.getYemekKodu() == yemekKodu) {
                return yemek;
            }
        }
        System.out.println("Yemek bulunamadı: Kod " + yemekKodu);
        return null;
    }

    /**
     * Belirtilen kategorideki yemekleri listeler
     * @param kategori Listelenecek kategori
     */
    public static void kategoriListele(String kategori) {
        System.out.println("\n=== " + kategori.toUpperCase() + " KATEGORİSİ ===");
        boolean bulundu = false;
        for (Yemek yemek : menudekiYemekler) {
            if (yemek.getKategori().equalsIgnoreCase(kategori) && yemek.isStokVarMi()) {
                yemek.bilgiGoster();
                bulundu = true;
            }
        }
        if (!bulundu) {
            System.out.println("Bu kategoride yemek bulunamadı.");
        }
    }

    /**
     * Menüdeki en pahalı yemeği bulur ve gösterir
     */
    public static void enPahaliYemek() {
        if (menudekiYemekler.isEmpty()) {
            System.out.println("Menüde yemek yok.");
            return;
        }

        Yemek enPahali = menudekiYemekler.get(0);
        for (Yemek yemek : menudekiYemekler) {
            if (yemek.getFiyat() > enPahali.getFiyat()) {
                enPahali = yemek;
            }
        }

        System.out.println("\n=== EN PAHALI YEMEK ===");
        enPahali.bilgiGoster();
    }

    /**
     * Tüm menüyü listeler
     */
    public static void menuGoster() {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║              RESTORAN MENÜSÜ                             ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");

        if (menudekiYemekler.isEmpty()) {
            System.out.println("Menüde henüz yemek yok.");
            return;
        }

        for (Yemek yemek : menudekiYemekler) {
            yemek.bilgiGoster();
        }
        System.out.println("\nToplam Yemek Sayısı: " + toplamYemekSayisi);
    }
}
