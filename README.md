# 🌱 springdi — Injection de Dépendances avec Spring

> Projet pédagogique illustrant les mécanismes d'injection de dépendances Spring sans modifier la couche métier (principe OCP).

---

## ✅ Prérequis

- ☕ JDK 11 ou supérieur
- 🔧 Maven 3.6+
- 💡 IntelliJ IDEA (ou tout autre IDE Java)
- 📦 Dépendance : `spring-context 5.3.x` ou `6.1.x`

---

## 📁 Structure du projet

```
springdi/
├── 📄 pom.xml
└── src/
    └── main/
        ├── java/
        │   ├── dao/
        │   │   ├── IDao.java              # Interface DAO
        │   │   ├── DaoLocal.java          # Implémentation principale  (42.0)
        │   │   └── DaoAlternatif.java     # Implémentation alternative (75.5)
        │   ├── metier/
        │   │   ├── IMetier.java           # Interface métier
        │   │   └── MetierImpl.java        # Logique métier (@Autowired IDao)
        │   └── presentation/
        │       └── Presentation2.java     # Point d'entrée + config Spring
        └── resources/
            └── app.properties            # Propriétés externes (optionnel)
```

---

## 🚀 Lancer le projet

<img width="1765" height="250" alt="Screenshot 2026-03-10 000413" src="https://github.com/user-attachments/assets/bae28f8c-5f50-4172-8a3c-fb1d4c03f7eb" />
