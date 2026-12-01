// The Jenkins pipeline of chapter 8: tests, PIT with a threshold, and the report kept
// also after a red run.
pipeline {
    agent any
    stages {
        stage('Tests') {
            steps { sh 'mvn -B -ntp test' }
        }
        stage('Mutation Testing') {
            steps {
                sh 'mvn -B -ntp test-compile org.pitest:pitest-maven:mutationCoverage -DoutputFormats=HTML,XML -DmutationThreshold=95'
            }
        }
    }
    post {
        always {
            archiveArtifacts artifacts: 'target/pit-reports/**', allowEmptyArchive: true
        }
    }
}
