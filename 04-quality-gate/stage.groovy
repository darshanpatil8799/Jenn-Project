// Stage 04 Quality Gate - CRITICAL webhook http://JENKINS_IP:8080/sonarqube-webhook/ SonarQube me add karo warna atkega.
// How to use: paste inside stages { } in numbered order. Outside stages = 'No such DSL method steps' error.

        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }
