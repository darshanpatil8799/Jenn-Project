#!/bin/bash
set -e
kubectl apply -f deployment.yaml
kubectl apply -f service.yaml
kubectl rollout status deployment/jenkins-demo-app --timeout=180s
kubectl get pods,svc -l app=jenkins-demo-app
