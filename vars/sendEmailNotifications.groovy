def call(String emailSubject, String emailBody, String recipients) {
    emailext (
        subject: subject,
        body: body,
        to: recipient,
        mimeType: 'text/html'
    )
    echo "Email sent with subject: ${subject} to: ${recipient}"
}
