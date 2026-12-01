// Experiment only: the pipeline of chapter 8 after a test class got lost, to see a red
// build that still archives its report.
pipeline {
    agent any
    stages {
        stage('A test class gets lost') {
            steps { sh 'rm src/test/java/io/github/astrapi69/mutantenjagd/PriceCalculatorTest.java' }
        }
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
