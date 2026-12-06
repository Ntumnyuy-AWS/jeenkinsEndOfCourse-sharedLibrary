
def call() {
    withCredentials([
        gitUsernamePassword(
            credentialsId: 'github-credentials',
            gitToolName: 'Default'
        )
    ]) {
        sh '''
            git config user.email "jenkins@example.com"
            git config user.name "jenkins"

            git add app/package.json

            git commit -m "ci: version bump" || echo "No changes to commit"

            git push https://github.com/Ntumnyuy-AWS/jenkinsEndOfCourse-exercisetwn.git HEAD:main
        '''
    }
}
