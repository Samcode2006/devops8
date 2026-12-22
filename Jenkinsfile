pipeline {
    agent any
    
    stages {
        stage('Build') {
            steps {
                echo 'Compiling Java program'
                bat 'javac Main.java'
            }
        }
        stage('Test') {
            steps {
                echo 'Running java app'
                bat 'java Main'
            }
        }
    }
}
