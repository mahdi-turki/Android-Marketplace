# 🛍️ Marketplace – Application Android

Une application de marketplace simple pour Android, écrite en **Java**. Les utilisateurs peuvent créer un compte, se connecter, publier des produits à vendre, les parcourir par catégorie, et ouvrir une page produit pour voir les informations du vendeur et l'appeler directement.

Toutes les données sont stockées localement sur l'appareil avec **SQLite** : l'application fonctionne entièrement hors ligne, sans serveur.

---

## ✨ Fonctionnalités

- **Authentification**
  - Création d'un compte (nom, téléphone, email, mot de passe)
  - Connexion avec email et mot de passe
  - Déconnexion depuis l'onglet Account
  - Un compte de test est créé automatiquement (voir ci-dessous)
- **Page d'accueil**
  - Cartes produit avec image, titre et prix
  - Chips de catégories défilantes (All, Books, Cameras, Cars, Clothes, Furniture) pour filtrer la liste
  - Bouton flottant **+** pour publier un nouveau produit
- **Ajout d'un produit**
  - Choix d'une photo depuis la galerie
  - Nom, prix, numéro de téléphone et catégorie
  - Le produit est lié à l'utilisateur connecté (le vendeur)
  - Il apparaît dans la liste dès sa publication
- **Page produit**
  - Grande image du produit, titre et prix
  - Nom du vendeur
  - Numéro de téléphone cliquable qui ouvre le composeur
  - Liste « Autres produits de ce vendeur », chacun ouvrant sa propre page produit

---

## 🔑 Compte de test

La base de données est remplie au premier lancement, vous pouvez donc vous connecter sans créer de compte :

| Email | Mot de passe |
|---|---|
| `test@test.com` | `123456` |

---

## 🧰 Technologies

| | |
|---|---|
| Langage | Java 11 |
| Interface | Layouts XML, Material Components (thème Material 3 clair) |
| Listes | `RecyclerView` + `MaterialCardView` |
| Barre de navigation | `BottomAppBar` + `FloatingActionButton` |
| Stockage | SQLite (`SQLiteOpenHelper`) |
| Session | `SharedPreferences` |
| Min SDK | 24 (Android 7.0) |
| Target SDK | 37 |

---

## 📁 Structure du projet

```
app/src/main
├── java/com/example/projet_dm_mahdi_turki_saifeddin_triki
│   ├── LoginActivity.java          Écran de connexion (lancement)
│   ├── RegisterActivity.java       Création de compte
│   ├── HomeActivity.java           Accueil : chips de catégories + liste de produits
│   ├── addProductActivity.java     Formulaire de publication d'un produit
│   ├── ProductDetailActivity.java  Page produit + autres produits du vendeur
│   ├── productAdapter.java         Adapter RecyclerView des cartes produit
│   ├── Helper.java                 Helper SQLite (tables + requêtes)
│   ├── Compte.java                 Modèle utilisateur
│   └── Product.java                Modèle produit
└── res
    ├── layout
    │   ├── activity_login.xml
    │   ├── activity_register.xml
    │   ├── activity_home.xml
    │   ├── activity_add_product.xml
    │   ├── activity_product_detail.xml
    │   └── carte_produit.xml       Une carte produit
    └── drawable                    Icônes et images
```

### Navigation dans l'application

```
LoginActivity ──► HomeActivity ──► ProductDetailActivity ──► ProductDetailActivity
     │                 │                                      (autres produits du vendeur)
     ▼                 ▼
RegisterActivity   addProductActivity
```

---

## 🗄️ Base de données

La base s'appelle `marketplace.db` (version 3) et est gérée par `Helper.java`.

**`user`**

| Colonne | Type | Remarques |
|---|---|---|
| `_id` | INTEGER | Clé primaire, auto-incrément |
| `nomPren` | TEXT | Nom complet |
| `tel` | TEXT | Numéro de téléphone |
| `mail` | TEXT | Unique |
| `pwd` | TEXT | Mot de passe |

**`products`**

| Colonne | Type | Remarques |
|---|---|---|
| `id` | INTEGER | Clé primaire, auto-incrément |
| `name` | TEXT | Titre du produit |
| `price` | REAL | |
| `category` | TEXT | Une des catégories des chips |
| `phone` | TEXT | Numéro de contact du vendeur pour ce produit |
| `image` | TEXT | URI de la photo choisie |
| `seller_id` | INTEGER | `_id` de l'utilisateur qui l'a publié |

Les mises à jour de la base sont gérées dans `onUpgrade` : la version 3 ajoute `seller_id` avec un `ALTER TABLE`, ce qui conserve les données existantes.

---

## 🚀 Démarrage

### Prérequis

- [Android Studio](https://developer.android.com/studio) (version récente)
- Un émulateur ou un appareil physique sous Android 7.0 (API 24) ou supérieur

### Lancer l'application

1. Clonez le dépôt :
   ```bash
   git clone https://github.com/<votre-nom-utilisateur>/<votre-depot>.git
   ```
2. Ouvrez le dossier du projet dans Android Studio (**File → Open**).
3. Attendez la fin de la synchronisation Gradle.
4. Cliquez sur **Run ▶** et choisissez un appareil.
5. Connectez-vous avec le [compte de test](#-compte-de-test).

> Si vous avez déjà installé une ancienne version de l'application sur le même appareil et que vous constatez un comportement inattendu, désinstallez-la ou effacez ses données, puis relancez.

---

## 🧪 Tester l'application

1. Connectez-vous avec `test@test.com` / `123456`.
2. Appuyez sur le bouton rouge **+** et publiez deux produits (choisissez une photo, remplissez les champs).
3. Les deux apparaissent sur la page d'accueil. Appuyez sur une catégorie pour filtrer.
4. Appuyez sur une carte produit pour ouvrir sa page.
5. Appuyez sur le numéro de téléphone pour ouvrir le composeur.
6. En bas de la page, ouvrez l'autre produit du vendeur.
7. Appuyez sur **Account** dans le pied de page pour voir votre profil et vous déconnecter.

---

## 🗺️ Améliorations possibles

- Modifier et supprimer ses propres produits
- Barre de recherche
- Stocker les mots de passe hachés au lieu de les garder en clair
- Mémoriser la session pour sauter l'écran de connexion au prochain lancement
- Charger les images avec Glide pour de meilleures performances avec les grandes photos
- Synchroniser les données entre utilisateurs avec un vrai serveur (par exemple Firebase Firestore et Storage)

---

## 👥 Auteurs

- **Mahdi Turki**
- **Saifeddin Triki**
