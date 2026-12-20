// Stage 01 Code Checkout - GitHub se code workspace me. Public repo, credential nahi chahiye.
// How to use: paste inside stages { } in numbered order. Outside stages = 'No such DSL method steps' error.

        stage('Code Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/sukhada30github/Jenkins-CICD-Pipeline-Project.git'
            }
        }
