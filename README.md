# Host Website using Jenkins CI/CD

## What is inside
- app/index.html — website page
- Dockerfile — Nginx image with the website
- Jenkinsfile — declarative pipeline: Checkout → Build → Test → Deploy
- docker-compose.yml — optional local run

## Steps on AWS EC2
1. Launch EC2 (Ubuntu/Amazon Linux), open ports 22, 8080 (Jenkins), 8081 (website) in Security Group.
2. Install Docker and Jenkins on EC2. Add jenkins user to docker group: sudo usermod -aG docker jenkins, then restart Jenkins.
3. Push this folder to a GitHub repo.
4. Jenkins → New Item → Pipeline → Pipeline script from SCM → Git → your repo URL → branch main → Script Path: Jenkinsfile.
5. Click Build Now. Pipeline builds image, tests it, deploys container on port 8081.
6. Open website: http://<EC2-PUBLIC-IP>:8081

## Freestyle job option
If you use Freestyle + Execute shell, paste:
docker build -t darshan-website:latest .
docker rm -f darshan-website || true
docker run -d --name darshan-website --restart unless-stopped -p 8081:80 darshan-website:latest
curl -f http://localhost:8081/

## Update flow
Change app/index.html → git push → Jenkins Build Now (or webhook) → new version live automatically. This is CI/CD.

## Kubernetes version
- k8s/deployment.yaml — 3 replicas, probes, resource limits
- k8s/service.yaml — NodePort 30081
- k8s/hpa.yaml — autoscaling 2 to 6 pods at 50% CPU (needs metrics-server)
- Jenkinsfile.k8s — Build → Push Docker Hub → kubectl apply → rollout

Manual deploy:
kubectl apply -f k8s/
kubectl get pods,svc
Open: http://<NODE-IP>:30081

For EKS, change Service type to LoadBalancer and remove nodePort.
