pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                git 'https://github.com/sameer-khan553/blog-test.git'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean package -DskipTests'
            }
        }

        stage('Docker Build') {
            steps {
                bat 'docker build -t my-spring-app:latest .'
            }
        }
    }
}