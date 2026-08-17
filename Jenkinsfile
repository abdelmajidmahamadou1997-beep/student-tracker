// Jenkinsfile — конвейер сборки (Задание 5)
//
// Шаги (в соответствии с заданием):
//   1. Получение исходного кода (git)
//   2. Компиляция кода программы и тестов (mvn)
//   3. Запуск тестов — только для веток feature/XXX (mvn)
//   4. Запуск статического анализатора checkstyle — только для ветки develop (mvn)
//   5. Измерение тестового покрытия (jacoco + mvn)
//   6. Инсталляция артефактов в локальный репозиторий, только при успехе всех
//      предыдущих шагов (mvn install)
//   7. Проверка критерия выпуска версии — процент покрытия строк (jacoco:check)
//   8. Публикация (копирование) артефакта в заданную папку

pipeline {
    agent any

    tools {
        maven 'Maven3'
        jdk 'JDK17'
    }

    environment {
        // Папка публикации готового артефакта (шаг 8)
        RELEASE_DIR = '/var/artifacts/student-tracker'
    }

    stages {

        stage('1. Checkout') {
            steps {
                checkout scm
            }
        }

        stage('2. Compile') {
            steps {
                sh 'mvn -B -ntp clean compile test-compile'
            }
        }

        stage('3. Tests (feature/XXX only)') {
            when {
                branch pattern: 'feature/.*', comparator: 'REGEXP'
            }
            steps {
                sh 'mvn -B -ntp test'
            }
        }

        stage('4. Static analysis: Checkstyle (develop only)') {
            when {
                branch 'develop'
            }
            steps {
                sh 'mvn -B -ntp checkstyle:check'
            }
        }

        stage('5. Test coverage (JaCoCo)') {
            steps {
                sh 'mvn -B -ntp test jacoco:report'
            }
            post {
                always {
                    recordCoverage tools: [[parser: 'JACOCO']]
                }
            }
        }

        stage('6. Install to local repository (on success only)') {
            steps {
                sh 'mvn -B -ntp install -DskipTests'
            }
        }

        stage('7. Release criteria check (coverage threshold)') {
            steps {
                // Порог задан в pom.xml (jacoco-maven-plugin, execution "check"): LINE >= 50%
                sh 'mvn -B -ntp jacoco:check'
            }
        }

        stage('8. Publish artifact') {
            steps {
                sh '''
                    mkdir -p "$RELEASE_DIR"
                    cp target/*.jar "$RELEASE_DIR"/
                '''
            }
        }
    }

    post {
        success {
            echo 'Пайплайн выполнен успешно. Артефакт опубликован.'
        }
        failure {
            echo 'Пайплайн завершился с ошибкой — артефакт не публикуется.'
        }
        always {
            archiveArtifacts artifacts: 'target/*.jar', allowEmptyArchive: true
            junit testResults: 'target/surefire-reports/*.xml', allowEmptyResults: true
        }
    }
}
