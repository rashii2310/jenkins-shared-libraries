def call(String imageName, String imageTag, String dockerUser) {
    withCredentials([usernamePassword(
        credentialsId: 'dockerhubcred',
        usernameVariable: 'dockerHubUser',
        passwordVariable: 'dockerHubPass'
    )]) {
        sh 'echo "$dockerHubPass" | docker login -u "$dockerHubUser" --password-stdin'
        sh "docker push ${dockerUser}/${imageName}:${imageTag}"
    }
}
}
