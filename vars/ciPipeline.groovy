
def call(Map config = [:]) {
    pipeline {
        agent any

        stages {
            stage('Checkout') {
                steps {
                    echo "Checking out ${config.appName}"
                    checkout scm
                }
            }

            stage('Build') {
                steps {
                    echo "Building ${config.appName}"
                    sh 'mvn clean compile'
                }
            }

            stage('Test') {
                steps {
                    echo "Testing ${config.appName}"
                    sh 'mvn test'
                }
            }

            stage('Package') {
                steps {
                    echo "Packaging ${config.appName}"
                    sh 'mvn package -DskipTests'
                }
            }
        }
    }
}
