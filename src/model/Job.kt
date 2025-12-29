package model

data class Job(
    val jobId: String,
    val jobAddress: String,
    val jobPosition: String
) {
    override fun toString(): String {
        return """
            Job ID: $jobId
            Address: $jobAddress
            Position: $jobPosition
            ${"-".repeat(30)}
        """.trimIndent()
    }
}