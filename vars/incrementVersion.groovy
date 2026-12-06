
def call() {
    dir("app") {
        sh "npm version minor --no-git-tag-version"

        def packageJson = readJSON file: 'package.json'
        def version = packageJson.version

        env.IMAGE_NAME = "${version}-${env.BUILD_NUMBER}"

        echo "New application version: ${version}"
        echo "Docker image tag: ${env.IMAGE_NAME}"
    }
}
