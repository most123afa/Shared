def call(String imageName, String tag, String dockerhubUser) {
    withCredentials([usernamePassword(
        credentialsId: 'dockerhub',
        usernameVariable: 'USER',
        passwordVariable: 'PASS'
    )]) {
        sh "docker login -u ${USER} -p ${PASS}"
        sh "docker push ${dockerhubUser}/${imageName}:${tag}"
    }
}
