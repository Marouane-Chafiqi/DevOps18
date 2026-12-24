#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
ctx=$(kubectl config current-context)
case "$ctx" in
  minikube) minikube image build -t spring-boot-demo:1.0 . ;;
  kind-*)   docker build -t spring-boot-demo:1.0 .
            kind load docker-image spring-boot-demo:1.0 --name "${ctx#kind-}" ;;
  *) echo "Contexte '$ctx' : script prevu pour Minikube ou Kind."; exit 1 ;;
esac
kubectl apply -f k8s/
kubectl rollout status deployment/mysql --timeout=300s
kubectl rollout status deployment/spring-boot-demo --timeout=300s
echo "OK. Lancez : kubectl port-forward svc/spring-boot-demo 8080:8080"
