package com.example.sosintervention;

import java.util.Locale;

/**
 * فئة الخبير (العامل المختص في الطوارئ المنزلية)
 * تحتوي على جميع المعطيات المطلوبة في نص المشروع
 */
public class Expert {

    // الخصائص (attributes)
    private String nom;
    private String specialite;
    private double tarifHoraire;   // السعر بالساعة بالدينار التونسي (DT)
    private String telephone;
    private String email;
    private double latitude;       // خط العرض
    private double longitude;      // خط الطول
    private boolean estDisponible; // هل الخبير متوفر ؟
    private int iconeResId;        // معرّف الأيقونة في drawable

    // المُنشئ (constructor)
    public Expert(String nom, String specialite, double tarifHoraire,
                  String telephone, String email, double latitude,
                  double longitude, boolean estDisponible, int iconeResId) {
        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }

    // الدوال المساعدة (getters)
    public String getNom() { return nom; }
    public String getSpecialite() { return specialite; }
    public double getTarifHoraire() { return tarifHoraire; }
    public String getTelephone() { return telephone; }
    public String getEmail() { return email; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public boolean isEstDisponible() { return estDisponible; }
    public int getIconeResId() { return iconeResId; }

    /** تنسيق السعر للعرض: مثال "45 DT/h" */
    public String getTarifFormate() {
        if (tarifHoraire == Math.floor(tarifHoraire)) {
            return String.format(Locale.getDefault(), "%d DT/h", (long) tarifHoraire);
        }
        return String.format(Locale.getDefault(), "%.1f DT/h", tarifHoraire);
    }
}