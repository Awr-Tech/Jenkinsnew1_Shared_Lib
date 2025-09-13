def call (string subject, string body, string recipient) {
    emailext (
        subject: subject,
        body: body,
        to: recipient,
        mimeType: 'text/html'
    )
    echo "Email sent with subject: ${subject} to: ${recipient}"
}