
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Getting code from GitHub'
                checkout scm
            }
        }

        stage('Compile') {
            steps {
                echo 'Compiling Java code'
                sh 'javac --add-modules jdk.httpserver HelloWorld.java'
            }
        }

        stage('Test') {
            steps {
                echo 'Checking class file'
                sh 'ls -l HelloWorld.class'
            }
        }

        stage('Deploy') {
            steps {
                echo 'Deploying Java application'

                sh '''
                if [ -f /tmp/helloworld-app.pid ]; then
                    kill $(cat /tmp/helloworld-app.pid) || true
                    sleep 2
                fi

                nohup java --add-modules jdk.httpserver HelloWorld \
                    > /tmp/helloworld-app.log 2>&1 \
                    < /dev/null &

                echo $! > /tmp/helloworld-app.pid

                sleep 2

                curl -f http://127.0.0.1:8081/
                '''
            }
        }
    }

    post {
        success {
            echo 'Application deployed successfully! sakhi'
        }

        failure {
            echo 'Deployment failed!'
        }
    }
}
