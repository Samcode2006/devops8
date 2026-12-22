pipeline {
    agent any

    triggers {
        githubPush()
    }

    stages {
        stage('Build') {
            steps {
                echo 'Compiling Java program'
                bat 'javac Main.java'
            }
        }

        stage('Test') {
            steps {
                echo 'Running Java application'
                bat 'java Main'
            }
        }
    }

    post {
        success {
            echo 'CI Pipeline Successful!'
        }
        failure {
            echo 'CI Pipeline Failed!'
        }
    }
}
