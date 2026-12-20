// Stage 02 Code Build - workspace check. Asli compile chahiye to mvn clean compile add karo.
// How to use: paste inside stages { } in numbered order. Outside stages = 'No such DSL method steps' error.

        stage('Code Build') {
            steps {
                echo 'Starting Code Build...'
                sh 'ls -la'
                echo 'Code Build Completed Successfully'
            }
        }
