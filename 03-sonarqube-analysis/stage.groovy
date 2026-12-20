// Stage 03 SonarQube Analysis - Prerequisite: SonarQube server name 'sonarqube1947' + token set ho.
// How to use: paste inside stages { } in numbered order. Outside stages = 'No such DSL method steps' error.

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('sonarqube1947') {
                    sh '$SCANNER_HOME/bin/sonar-scanner -Dsonar.projectKey=jenkins-cicd -Dsonar.projectName=Jenkins-CICD-Pipeline-Project -Dsonar.sources=jenkins-pipeline-project-files'
                }
            }
        }
