def call(Map config = [:]) {
    def imageName = config.imageName ?: error("Image name is required")
    def imageTag = config.imageTag ?: 'latest'
    def credentials = config.credentials ?: 'dockerhubcred'

    echo "Pushing Docker image: ${imageName}:${imageTag}"

    withCredentials([usernamePassword(
        credentialsId: credentials,
        usernameVariable: 'dockerHubUser',
        passwordVariable: 'dockerHubPass'
    )]) {
        sh """
            echo "\$dockerHubPass" | docker login -u "\$dockerHubUser" --password-stdin
            docker image tag ${imageName}:${imageTag} "\$dockerHubUser/${imageName}:${imageTag}"
            docker image tag ${imageName}:${imageTag} "\$dockerHubUser/${imageName}:latest"
            docker push "\$dockerHubUser/${imageName}:${imageTag}"
            docker push "\$dockerHubUser/${imageName}:latest"
        """
    }
}
