pipeline {
    agent any
    environment {
        IMAGE = "darshan-website"
        CONTAINER = "darshan-website"
        PORT = "8081"
    }
    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Build Docker Image') {
            steps { sh 'docker build -t $IMAGE:$BUILD_NUMBER -t $IMAGE:latest .' }
        }
        stage('Test') {
            steps {
                sh '''
                docker rm -f test-website || true
                docker run -d --name test-website -p 18081:80 $IMAGE:latest
                sleep 3
                curl -f http://localhost:18081/ | grep -i "Darshan"
                docker rm -f test-website
                '''
            }
        }
        stage('Deploy') {
            steps {
                sh '''
                docker rm -f $CONTAINER || true
                docker run -d --name $CONTAINER --restart unless-stopped -p $PORT:80 $IMAGE:latest
                sleep 3
                curl -f http://localhost:$PORT/
                '''
            }
        }
    }
    post {
        success { echo "Website deployed: http://<EC2-PUBLIC-IP>:8081" }
        failure { echo "Pipeline failed. Check console output." }
    }
}
