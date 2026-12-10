# Fonctionnalites implementees

- Classe Expert (nom, specialite, tarifHoraire, telephone, email, latitude, longitude, estDisponible, iconeResId)
- ArrayList de 12 experts charges au lancement
- Filtre dynamique "Afficher uniquement les disponibles" (meme adaptateur, sans nouvelle instance)
- ListView avec ExpertAdapter heritant de ArrayAdapter<Expert>
- Pastille verte/rouge selon la disponibilite
- Expert indisponible et tarif > 50 DT : fond gris clair, tarif rouge barre
- Intent explicite vers DetailActivity (cles putExtra prefixees par YB_)
- Fiche detaillee avec rang "Intervenant n°X sur N"
- Intents implicites : Appeler, Localiser, Demander un devis
- Verification resolveActivity() et Toast en cas d'absence d'application
- Message du devis signe "Yahya Bellil"
