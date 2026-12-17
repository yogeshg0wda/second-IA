pipeline {
    agent any

    stages {
        stage('Build and Test') {
            steps {
                bat 'mvn clean package'
            }
        }
        stage('SonarQube Analysis') {
            steps {
                bat 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:3.11.0.3922:sonar -Dsonar.projectKey=my-docker-app -Dsonar.host.url=http://localhost:9000 -Dsonar.token=sqa_a1e9d5be3b9ff33db32759cee0a05b69843ba3a5'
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
