
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Getting source code from GitHub'
                checkout scm
            }
        }

        stage('Compile') {
            steps {
                echo 'Compiling Java Application'
                sh 'javac HelloWorld.java'
            }
        }

        stage('Test') {
            steps {
                echo 'Checking generated class file'
                sh 'ls -l HelloWorld.class'
            }
        }

        stage('Run') {
            steps {
                echo 'Running Java Application'
                sh 'java HelloWorld'
            }
        }
    }

    post {
        success {
            echo 'Java CI Pipeline Successful!'
        }

        failure {
            echo 'Java CI Pipeline Failed!'
        }
    }
}
