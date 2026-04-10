def call(String sonarName, String projectName, String projectKey) {
    withSonarQubeEnv(sonarName) {
        sh """
            $SONAR_HOME/bin/sonar-scanner \
            -Dsonar.projectName=${projectName} \
            -Dsonar.projectKey=${projectKey}
        """
    }
}
