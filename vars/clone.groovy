def call(String url, String branch) {
    echo "cloning url=[${url}] branch=[${branch}]"
    git url: url, branch: branch
    echo "code cloning successful"
}
