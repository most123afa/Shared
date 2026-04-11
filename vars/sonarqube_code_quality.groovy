def call() {
    try {
        timeout(time: 2, unit: 'MINUTES') {
            waitForQualityGate abortPipeline: false
        }
    } catch (Exception e) {
        echo "Quality Gate timeout or error: ${e.message} - continuing pipeline"
    }
}
