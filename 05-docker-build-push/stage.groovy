// Stage 05 Docker Build & Push - Prerequisite: Docker Pipeline plugin, credential 'docker-cred', jenkins docker group me.
// How to use: paste inside stages { } in numbered order. Outside stages = 'No such DSL method steps' error.

        stage('Docker Build & Push') {
            steps {
                withDockerRegistry(credentialsId: 'docker-cred', url: 'https://index.docker.io/v1/') {
                    sh 'docker build -t vinitshimpi/jenkins-demo-app:latest ./jenkins-pipeline-project-files'
                    sh 'docker push vinitshimpi/jenkins-demo-app:latest'
                }
            }
        }
