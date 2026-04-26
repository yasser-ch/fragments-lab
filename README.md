# 🌌 Cosmos Lab — Fragments Explorer

> TP Android Studio · Navigation entre Fragments · Glassmorphism × Cosmos

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Status](https://img.shields.io/badge/Status-Terminé-brightgreen?style=for-the-badge)

---

## 🎬 Démo



https://github.com/user-attachments/assets/fe51cab6-9c50-4e85-8af2-947bca66532a



---

## 📱 Présentation

**Cosmos Lab** est une application Android développée dans le cadre d'un TP sur les **Fragments dynamiques**.
L'interface adopte un style **Glassmorphism × Cosmos** : fond sombre, cartes translucides, accents néon violet et cyan.

---

## ✨ Fonctionnalités

### 🚀 Fragment Mission (FragmentOne)
- Affichage d'un **journal de bord** spatial
- Bouton **"Envoyer une transmission"** qui génère des messages aléatoires
- **Card Cycle de Vie** : affiche en temps réel les événements `onViewCreated()`, `onResume()`, `onPause()`

### ⚡ Fragment Propulsion (FragmentTwo)
- Contrôle de puissance via une **SeekBar** (0% → 100%)
- Affichage dynamique du **statut moteur** selon le niveau
- **Sauvegarde d'état** lors de la rotation de l'écran (`onSaveInstanceState`)

### 🔀 Navigation
- Tabs **Mission / Propulsion** avec animation `fade_in / fade_out`
- Gestion de la **pile de retour** (bouton back du téléphone)
- Tab active mise en évidence visuellement

---

## 🧠 Concepts appris

| Concept | Description |
|---|---|
| `Fragment` | Créer et utiliser des fragments dynamiques dans une activité |
| `FragmentManager` | Naviguer entre plusieurs fragments |
| `FragmentTransaction` | Remplacer, animer et empiler les fragments |
| `onSaveInstanceState` | Sauvegarder l'état lors d'une rotation |
| Cycle de vie | Comprendre `onViewCreated`, `onResume`, `onPause` |
| Events | Gérer les clics, SeekBar et mises à jour UI |

---

## 🗂️ Structure du projet

app/src/main/
├── java/com/example/fragments_lab/
│   ├── MainActivity.java       # Activité principale + navigation
│   ├── FragmentOne.java        # Fragment Mission
│   └── FragmentTwo.java        # Fragment Propulsion
└── res/
├── layout/
│   ├── activity_main.xml
│   ├── fragment_one.xml
│   └── fragment_two.xml
├── drawable/
│   ├── bg_glass_card.xml
│   ├── bg_tab_container.xml
│   ├── bg_tab_active.xml
│   └── bg_button_cosmos.xml
└── values/
├── colors.xml
└── themes.xml

---

## 🚀 Lancer le projet

1. Clone le repo :
```bash
git clone https://github.com/tonnom/fragments-lab.git
```
2. Ouvre le projet dans **Android Studio**
3. Lance sur un émulateur ou un appareil physique ▶

---

## 👨‍💻 Développé avec

- **Android Studio**
- **Java**
- **MaterialComponents** (thème)
- **FragmentManager / FragmentTransaction**

##Auteur
Yasser Chettour Étudiant en Ingénierie Cybersécurité à l'École Nationale des Sciences Appliquées de Marrakech,Université Cadi Ayyad.
