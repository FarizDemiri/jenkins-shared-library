def call(String imageName) {
    script {
        echo "Building the docker image via Shared Library..."
        // We handle the build logic here, centrally.
        // If we ever need to change how we build (e.g. adding build args), 
        // we change it here ONCE, and all pipelines update automatically.
        docker.build(imageName, "--no-cache .")
    }
}
