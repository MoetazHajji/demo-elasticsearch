# 🚀 Intégration d'Elasticsearch avec Java (Projet Démonstration)

Ce projet est une **implémentation minimale et fonctionnelle** d'Elasticsearch avec Java.  
Il montre comment :
- Se connecter à un cluster Elasticsearch local (avec ou sans sécurité)
- Créer un index
- Indexer un document
- Effectuer une recherche textuelle
- Sérialiser correctement les dates avec `Instant` grâce à Jackson

---

## 🧰 Prérequis

- ☕ **Java 17+**
- 🐳 **Docker** (pour lancer Elasticsearch en local)
- 🧰 **Maven**
- 🔐 (Optionnel) Compte Elasticsearch avec user/password si la sécurité est activée

---

## 🐳 Lancer Elasticsearch en local

```bash
docker run --name es-dev -p 9200:9200   -e "discovery.type=single-node"   -e "xpack.security.enabled=false"   docker.elastic.co/elasticsearch/elasticsearch:8.12.2
```

👉 Une fois lancé, ouvrez [http://localhost:9200](http://localhost:9200) pour vérifier.

> ⚠️ En production, **ne jamais désactiver la sécurité**. Utilisez TLS + API Keys / Basic Auth + rôles.

---

## 🧱 Structure du projet

```
elasticsearch-java-demo/
├── pom.xml
├── README.md
└── src/
   └── main/
      ├── java/demo/elasticsearch/
      │  ├── EsClientFactory.java
      │  ├── PostDoc.java
      │  ├── PostsRepository.java
      │  └── DemoApp.java
      └── resources/
```

---

## 📦 Installation des dépendances

Les principales dépendances Maven sont :
- `co.elastic.clients:elasticsearch-java`
- `org.apache.httpcomponents.client5:httpclient5`
- `com.fasterxml.jackson.core:jackson-databind`
- `com.fasterxml.jackson.datatype:jackson-datatype-jsr310` ✅ pour gérer `Instant`

```bash
mvn clean install
```

---

## 🧠 Configuration Jackson pour `Instant`

Dans `EsClientFactory.java` :

```java
ObjectMapper objectMapper = new ObjectMapper()
    .registerModule(new JavaTimeModule())
    .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
```

Cela permet de convertir automatiquement les champs de type `Instant` en format ISO-8601.

---

## 🧪 Exécuter l'application

```bash
mvn -q exec:java -Dexec.mainClass="demo.elasticsearch.DemoApp"
```

👉 Cela va :
- Créer l'index `posts` s’il n’existe pas
- Indexer un document exemple
- Exécuter une recherche textuelle simple

---

## 🧰 Exemple de document indexé

```json
{
  "id": "12345",
  "title": "Découvrir Elasticsearch",
  "content": "Une introduction rapide à Elasticsearch et Java.",
  "author": "Alice",
  "tags": ["java", "elasticsearch"],
  "publishedAt": "2025-10-20T12:00:00Z"
}
```

---

## 🔒 Sécurité

En développement, on peut utiliser `http` sans sécurité.  
En production :
- Activez `xpack.security.enabled=true`
- Utilisez HTTPS + Basic Auth ou API Keys
- Donnez des rôles minimum à vos utilisateurs

---

## 🧪 Tests (optionnel)

Vous pouvez utiliser [Testcontainers](https://www.testcontainers.org/) pour lancer Elasticsearch en CI/CD.

```java
@Container
static ElasticsearchContainer ES = new ElasticsearchContainer(
  "docker.elastic.co/elasticsearch/elasticsearch:8.12.2"
).withEnv("xpack.security.enabled", "false");
```

---

## 📝 Licence

- Ce projet utilise le client officiel Java d'Elasticsearch.
- Elasticsearch® est une marque déposée d'Elastic N.V.

---

## 📢 Exemple de post LinkedIn

> 💬 **Titre** : J’ai intégré Elasticsearch dans une app Java en 10 minutes 🚀
>
> J’ai créé un projet minimal pour connecter une application Java à Elasticsearch :
> - Client officiel Java 8.x ✅
> - Création d’index + indexation 📄
> - Recherche textuelle simple 🔍
> - Gestion des dates avec `Instant` 🕒
>
> 🧭 Objectif : fournir une base propre et rapide à réutiliser dans vos projets.
>
> 📂 Code disponible sur GitHub *(lien à insérer)*
>
> #java #elasticsearch #opensource #dev #search

---

👨‍💻 **Auteur** : Votre Moetaz HAJJI  
📅 Date : Octobre 2025  
📜 Licence : libre / éducative
