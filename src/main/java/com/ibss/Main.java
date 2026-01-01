package com.ibss;

/**
 * JAVA PROGRAMLAMAYA GİRİŞ - ÖDEV 1
 * RESTORAN SİPARİŞ YÖNETİM SİSTEMİ
 *
 * Bu sınıf, restoran yönetim sisteminin tüm özelliklerini test eder
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║   RESTORAN SİPARİŞ YÖNETİM SİSTEMİ - TEST SENARYOSU       ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        // ========================================
        // 1. MENÜ OLUŞTURMA (En az 5 yemek)
        // ========================================
        System.out.println(">>> ADIM 1: MENÜ OLUŞTURULUYOR...\n");

        // Çorbalar
        Yemek mercimekCorbasi = new Yemek("Mercimek Çorbası", 40.0, "Çorba");
        Yemek ezogelin = new Yemek("Ezogelin Çorbası", 45.0, "Çorba");

        // Ana Yemekler
        Yemek adanaKebap = new Yemek("Adana Kebap", 180.0, "Ana Yemek");
        Yemek urfa = new Yemek("Urfa Kebap", 180.0, "Ana Yemek");
        Yemek tavukSis = new Yemek("Tavuk Şiş", 140.0, "Ana Yemek");

        // Tatlılar
        Yemek kunefe = new Yemek("Künefe", 90.0, "Tatlı");
        Yemek baklava = new Yemek("Baklava", 85.0, "Tatlı");

        // İçecekler
        Yemek kola = new Yemek("Kola", 25.0, "İçecek");
        Yemek ayran = new Yemek("Ayran", 15.0, "İçecek");
        Yemek cay = new Yemek("Çay", 10.0, "İçecek");

        // Menüyü göster
        Yemek.menuGoster();

        // Kategori bazlı listeleme
        Yemek.kategoriListele("Çorba");
        Yemek.kategoriListele("Ana Yemek");

        bekle();

        // ========================================
        // 2. MASA OLUŞTURMA (3 adet masa)
        // ========================================
        System.out.println("\n>>> ADIM 2: MASALAR OLUŞTURULUYOR...\n");

        Masa masa1 = new Masa(1, 4);  // 4 kişilik masa
        Masa masa2 = new Masa(2, 2);  // 2 kişilik masa
        Masa masa3 = new Masa(3, 6);  // 6 kişilik masa

        System.out.println("✓ 3 adet masa oluşturuldu.");
        System.out.println("  - Masa 1: 4 kişilik");
        System.out.println("  - Masa 2: 2 kişilik");
        System.out.println("  - Masa 3: 6 kişilik");

        bekle();

        // ========================================
        // 3. SİPARİŞ SÜRECİ - MASA 1
        // ========================================
        System.out.println("\n>>> ADIM 3: MASA 1 İŞLEMLERİ...\n");

        // Masa 1'i aç
        masa1.setAcilisZamani("12:30");
        masa1.masaAc();

        // Masa 1'e siparişler ekle
        System.out.println();
        masa1.siparisEkle(mercimekCorbasi, 2);              // 2 adet çorba
        masa1.siparisEkle(adanaKebap, 1, "Acılı olsun");   // 1 adet kebap (notlu)
        masa1.siparisEkle(tavukSis, 2);                     // 2 adet tavuk şiş
        masa1.siparisEkle(kola, 2);                         // 2 adet kola
        masa1.siparisEkle(ayran, 1);                        // 1 adet ayran

        // Masa 1'in durumunu göster
        masa1.masaDurumuGoster();

        bekle();

        // ========================================
        // 4. SİPARİŞ SÜRECİ - MASA 2
        // ========================================
        System.out.println("\n>>> ADIM 4: MASA 2 İŞLEMLERİ...\n");

        // Masa 2'yi aç
        masa2.setAcilisZamani("13:00");
        masa2.masaAc();

        // Masa 2'ye siparişler ekle
        System.out.println();
        masa2.siparisEkle(ezogelin, 2);                    // 2 adet çorba
        masa2.siparisEkle(urfa, 2);                        // 2 adet urfa kebap
        masa2.siparisEkle(kunefe, 2, "Sıcak gelsin");     // 2 adet künefe (notlu)
        masa2.siparisEkle(cay, 2);                         // 2 adet çay

        // Masa 2'nin durumunu göster
        masa2.masaDurumuGoster();

        // Bir siparişi iptal et
        System.out.println("--- Sipariş İptali ---");
        masa2.siparisIptal(2);  // Künefe siparişini iptal et

        // Güncellenmiş durumu göster
        masa2.masaDurumuGoster();

        bekle();

        // ========================================
        // 5. HESAP KAPATMA
        // ========================================
        System.out.println("\n>>> ADIM 5: HESAP KAPATMA İŞLEMLERİ...\n");

        // Masa 1'in hesabını kapat
        masa1.hesapKapat();

        bekle();

        // Masa 2'nin hesabını kapat
        masa2.hesapKapat();

        bekle();

        // ========================================
        // 6. GENEL RAPORLAR
        // ========================================
        System.out.println("\n>>> ADIM 6: GÜN SONU RAPORLARI...\n");

        // Gün sonu ciro raporu
        Masa.genelCiroRaporu();

        // En pahalı yemek
        Yemek.enPahaliYemek();

        // Toplam yemek sayısı
        System.out.println("\n=== İSTATİSTİKLER ===");
        System.out.println("Menüdeki Toplam Yemek Sayısı: " + Yemek.getToplamYemekSayisi());

        // ========================================
        // 7. EK TESTLER - Yemek Arama
        // ========================================
        System.out.println("\n>>> EK TEST: Yemek Arama...\n");

        Yemek bulunanYemek = Yemek.yemekAra(3);
        if (bulunanYemek != null) {
            System.out.println("Bulunan yemek:");
            bulunanYemek.bilgiGoster();
        }

        // Olmayan yemek arama testi
        Yemek.yemekAra(999);

        // ========================================
        // 8. EK TESTLER - Stok Yönetimi
        // ========================================
        System.out.println("\n>>> EK TEST: Stok Durumu Değiştirme...\n");

        System.out.println("Baklava stok durumu değiştiriliyor:");
        baklava.stokDurumuDegistir();

        // Stokta olmayan yemeğe sipariş verme denemesi
        System.out.println("\nMasa 3'e stokta olmayan yemek siparişi veriliyor:");
        masa3.masaAc();
        masa3.siparisEkle(baklava, 1);  // Stokta yok, eklenmemeli

        // Stoku tekrar açalım
        baklava.stokDurumuDegistir();

        // ========================================
        // 9. EK TESTLER - Fiyat Güncelleme
        // ========================================
        System.out.println("\n>>> EK TEST: Fiyat Güncelleme...\n");

        cay.fiyatGuncelle(12.0);

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              TEST SENARYOSU TAMAMLANDI!                    ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }

    /**
     * Ekranı okumak için kısa bir bekleme yapar
     */
    private static void bekle() {
        System.out.println("\n[Enter tuşuna basın...]");
        try {
            System.in.read();
        } catch (Exception e) {
            // Hata yoksay
        }
    }
}