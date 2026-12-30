# TP 33 : Déploiement d'une application Spring Boot sur Kubernetes

## Déploiement
```bash
kubectl apply -f k8s/deployment.yaml
kubectl apply -f k8s/service.yaml
kubectl get pods
kubectl get svc spring-boot-service
```
- Service exposé via `NodePort` sur le port `30080`.
