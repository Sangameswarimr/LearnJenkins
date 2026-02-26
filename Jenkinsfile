pipeline {
    agent any

    stages {
        stage('Clone Code') {
            steps {
                echo 'Cloning repository...'
            }
        }

        stage('Build') {
            steps {
                echo 'Compiling Java file...'
                bat 'javac SwapNumbers.java'   // Use 'sh' for Linux
            }
        }

        stage('Run') {
            steps {
                echo 'Running program...'
                bat 'java SwapNumbers.java'   // Use 'sh' for Linux
            }
        }
    }
}