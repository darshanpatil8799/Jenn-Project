pipeline {
    agent any
    tools {
        jdk 'jdk1947'
        maven 'maven1947'
    }
    environment {
        SCANNER_HOME = tool 'sonar-scanner'
    }
    stages {
        stage('Code Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/sukhada30github/Jenkins-CICD-Pipeline-Project.git'
            }
        }
        stage('Code Build') {
            steps {
                echo 'Starting Code Build...'
                sh 'ls -la'
                echo 'Code Build Completed Successfully'
            }
        }
        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('sonarqube1947') {
                    sh '$SCANNER_HOME/bin/sonar-scanner -Dsonar.projectKey=jenkins-cicd -Dsonar.projectName=Jenkins-CICD-Pipeline-Project -Dsonar.sources=jenkins-pipeline-project-files'
                }
            }
        }
        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }
        stage('Docker Build & Push') {
            steps {
                withDockerRegistry(credentialsId: 'docker-cred', url: 'https://index.docker.io/v1/') {
                    sh 'docker build -t vinitshimpi/jenkins-demo-app:latest ./jenkins-pipeline-project-files'
                    sh 'docker push vinitshimpi/jenkins-demo-app:latest'
                }
            }
        }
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
    }
    post {
        always {
            echo 'Pipeline completed successfully!'
        }
    }
}
