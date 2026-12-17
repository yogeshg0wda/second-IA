pipeline {
    agent any

    stages {
        stage('Build and Test') {
            steps {
                bat 'mvn clean package'
            }
        }
        stage('Build Docker Image') {
            steps {
                bat 'docker build -t my-docker-app:latest .'
            }
        }
        stage('Run Container') {
            steps {
                bat 'docker stop my-running-app || exit 0'
                bat 'docker rm my-running-app || exit 0'
                bat 'docker run -d --name my-running-app my-docker-app:latest'
            }
        }
    }
}
