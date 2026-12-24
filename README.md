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

## ScreenShots
<img width="256" height="220" alt="Capture d&#39;écran 2026-12-24 224654" src="https://github.com/user-attachments/assets/6de2077b-54a8-448e-8c31-322871edd525" />
<img width="552" height="294" alt="Capture d&#39;écran 2026-12-24 224703" src="https://github.com/user-attachments/assets/a289914d-5d58-49ea-beeb-940abd64c60d" />
<img width="389" height="167" alt="Capture d&#39;écran 2026-12-24 224714" src="https://github.com/user-attachments/assets/495d140b-791a-4e87-9e3f-e59b234b1025" />
<img width="434" height="241" alt="Capture d&#39;écran 2026-12-24 224729" src="https://github.com/user-attachments/assets/e14d03c5-f98c-4175-9c80-7aa388db779f" />

