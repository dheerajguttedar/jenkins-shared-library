
def call(Map config = [:]) {
    pipeline {
        agent any

        stages {
            stage('Checkout') {
                steps {
                    echo "Checkout stage for ${config.appName}"
                }
            }

            stage('Build') {
                steps {
                    echo "Building ${config.appName}"
                }
            }

            stage('Test') {
                steps {
                    echo "Testing ${config.appName}"
                }
            }

            stage('Package') {
                steps {
                    echo "Packaging ${config.appName}"
                }
            }
        }
    }
}
