
def call() {
    withCredentials([
        usernamePassword(
            credentialsId: 'docker-credentials',
            usernameVariable: 'USER',
            passwordVariable: 'PASS'
        )
    ]) {
        sh "docker build -t nsairun/myapp:${env.IMAGE_NAME} ."

        sh 'echo $PASS | docker login -u $USER --password-stdin'

        sh "docker push nsairun/myapp:${env.IMAGE_NAME}"
    }
}
