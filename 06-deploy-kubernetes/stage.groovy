// Stage 06 Deploy to Kubernetes - Prerequisite: kubectl, Jenkins kubeconfig access, port 30080 open. Standalone yaml isi folder me.
// How to use: paste inside stages { } in numbered order. Outside stages = 'No such DSL method steps' error.

        stage('Deploy to Kubernetes') {
            steps {
                sh '''
                    cat > deployment.yaml <<'EOF'
apiVersion: apps/v1
kind: Deployment
metadata:
  name: jenkins-demo-app
  labels:
    app: jenkins-demo-app
spec:
  replicas: 2
  selector:
    matchLabels:
      app: jenkins-demo-app
  template:
    metadata:
      labels:
        app: jenkins-demo-app
    spec:
      containers:
        - name: jenkins-demo-app
          image: vinitshimpi/jenkins-demo-app:latest
          imagePullPolicy: Always
          ports:
            - containerPort: 8080
          readinessProbe:
            tcpSocket:
              port: 8080
            initialDelaySeconds: 10
            periodSeconds: 5
          resources:
            requests:
              cpu: "100m"
              memory: "256Mi"
            limits:
              cpu: "500m"
              memory: "512Mi"
EOF
                    cat > service.yaml <<'EOF'
apiVersion: v1
kind: Service
metadata:
  name: jenkins-demo-app
  labels:
    app: jenkins-demo-app
spec:
  type: NodePort
  selector:
    app: jenkins-demo-app
  ports:
    - port: 80
      targetPort: 8080
      nodePort: 30080
EOF
                    kubectl apply -f deployment.yaml
                    kubectl apply -f service.yaml
                    kubectl rollout status deployment/jenkins-demo-app --timeout=180s
                    kubectl get pods,svc -l app=jenkins-demo-app
                '''
            }
        }
