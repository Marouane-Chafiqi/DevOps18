# Lab ConfigMaps et Secrets

## Installation (Linux, macOS, Git Bash)
    ./install.sh

## Installation manuelle (PowerShell, Minikube)
    minikube start
    minikube image build -t spring-boot-demo:1.0 .
    kubectl apply -f k8s/

## Test
    kubectl get pods
    kubectl port-forward svc/spring-boot-demo 8080:8080
Ouvrir http://localhost:8080/hello et http://localhost:8080/db

## Modifier sans rebuild
    kubectl edit configmap app-config-file
    kubectl rollout restart deployment spring-boot-demo

## Tester le fichier monté
Les variables d'environnement sont prioritaires sur le fichier.
Supprimer le bloc envFrom de k8s/04-app.yaml, puis : kubectl apply -f k8s/04-app.yaml

## Commandes CLI demandées par le lab
    kubectl create configmap app-config --from-literal=app.message="Bonjour depuis ConfigMap!" --from-literal=app.environment=dev
    kubectl create secret generic db-credentials --from-literal=username=dbuser --from-literal=password=SuperSecretPwd123

## Nettoyage
    kubectl delete -f k8s/
