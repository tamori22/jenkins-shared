def call() {
  sh '''
    set -eux

    docker pull semgrep/semgrep:latest

    docker run --rm \
      -e SEMGREP_APP_TOKEN="${SEMGREP_APP_TOKEN:-}" \
      -v "$(pwd):$(pwd)" \
      --workdir "$(pwd)" \
      semgrep/semgrep:latest \
      semgrep ci --json -o semgrep-report.json
  '''
}
