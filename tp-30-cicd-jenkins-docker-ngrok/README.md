# TP 30 : Pipeline CI/CD avec Jenkins, GitHub, Docker et ngrok

1. Démarrer Jenkins et exposer le webhook avec `ngrok http 8080`.
2. Configurer le webhook GitHub (`https://<ngrok-url>/github-webhook/`).
3. Utiliser le `Jenkinsfile` fourni pour exécuter `Checkout -> Build & Test -> Docker Build -> Deploy`.
