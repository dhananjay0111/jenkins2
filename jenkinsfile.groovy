
pipeline {
    agent any

    stages {

        stage('Git Checkout') {
            steps {
                echo 'Fetching latest code from GitHub...'

                git branch: 'main',
                    url: 'https://github.com/dhananjay0111/jenkins2.git'
            }
        }

        stage('Build') {
            steps {
                echo 'Building application...'
                sh 'ls -la'
                sh 'test -f index.html'
            }
        }

        stage('Test') {
            steps {
                echo 'Testing application...'
                sh 'grep -q "Welcome to My Website" index.html'
                echo 'Testing completed successfully!'
            }
        }

        stage('Deploy') {
            steps {
                echo 'Deploying application to Apache...'

                sh '''
                    sudo cp index.html /var/www/html/index.html
                    sudo systemctl reload httpd
                '''
            }
        }
    }

    post {
        success {
            echo 'SUCCESS: GitHub code deployed to Apache!'
        }

        failure {
            echo 'FAILED: Check Jenkins Console Output.'
        }

        always {
            echo 'Pipeline execution finished.'
        }
    }
}
