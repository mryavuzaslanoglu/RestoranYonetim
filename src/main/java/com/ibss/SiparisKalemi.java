package com.ibss;

/**
 * SiparisKalemi sınıfı - Bir masaya verilen siparişin detayını tutar
 * Örnek: "2 adet Mercimek Çorbası, Az tuzlu" bir sipariş kalemidir
 *
 * COMPOSITION: Bu sınıf Yemek nesnesini içinde tutar (has-a ilişkisi)
 */
public class SiparisKalemi {
    // ========================================
    // ÖZELLIKLER (Private Fields)
    // ========================================
    private Yemek urun;          // Composition - Sipariş verilen yemek nesnesi
    private int adet;
    private String notlar;
    private double kalemTutari;  // Birim Fiyat * Adet

    // ========================================
    // CONSTRUCTOR 1 - Tam Parametreli
    // ========================================
    /**
     * SiparisKalemi constructor - Tüm parametrelerle
     * @param urun Sipariş edilen yemek nesnesi
     * @param adet Sipariş adedi
     * @param notlar Sipariş notları (örn: "Az pişmiş", "Buzsuz")
     */
    public SiparisKalemi(Yemek urun, int adet, String notlar) {
        this.urun = urun;
        this.adet = adet;
        this.notlar = notlar;
        this.kalemTutari = tutarHesapla();  // Tutarı otomatik hesapla
    }

    // ========================================
    // CONSTRUCTOR 2 - Constructor Overloading
    // ========================================
    /**
     * SiparisKalemi constructor - Notlar olmadan (Varsayılan "Standart")
     * @param urun Sipariş edilen yemek nesnesi
     * @param adet Sipariş adedi
     */
    public SiparisKalemi(Yemek urun, int adet) {
        this(urun, adet, "Standart");  // Diğer constructor'ı çağır
    }

    // ========================================
    // GETTER ve SETTER METOTLARI
    // ========================================

    /**
     * Yemek nesnesini döndürür
     * @return Siparişteki yemek nesnesi
     */
    public Yemek getUrun() {
        return urun;
    }

    public void setUrun(Yemek urun) {
        this.urun = urun;
        this.kalemTutari = tutarHesapla();  // Yemek değişince tutarı yeniden hesapla
    }

    public int getAdet() {
        return adet;
    }

    public void setAdet(int adet) {
        this.adet = adet;
        this.kalemTutari = tutarHesapla();  // Adet değişince tutarı yeniden hesapla
    }

    public String getNotlar() {
        return notlar;
    }

    public void setNotlar(String notlar) {
        this.notlar = notlar;
    }

    public double getKalemTutari() {
        return kalemTutari;
    }

    // ========================================
    // METOTLAR
    // ========================================

    /**
     * Kalem tutarını hesaplar ve günceller
     * @return Hesaplanan tutar (Birim Fiyat * Adet)
     */
    public double tutarHesapla() {
        if (urun != null) {
            this.kalemTutari = urun.getFiyat() * adet;
            return this.kalemTutari;
        }
        return 0;
    }

    /**
     * Sipariş kaleminin bilgilerini formatlanmış şekilde yazdırır
     * Format: "Mercimek Çorbası x 2 : 80.0 TL (Not: Az tuzlu)"
     */
    public void bilgiYazdir() {
        if (urun != null) {
            System.out.printf("  %s x %d : %.1f TL (Not: %s)%n",
                    urun.getYemekAdi(), adet, kalemTutari, notlar);
        }
    }

    /**
     * Sipariş kaleminin detaylı bilgilerini döndürür
     * @return Sipariş bilgisi string olarak
     */
    @Override
    public String toString() {
        return String.format("%s x %d : %.1f TL (Not: %s)",
                urun.getYemekAdi(), adet, kalemTutari, notlar);
    }
}
