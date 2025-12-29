package service

import model.Job

class JobService {
    private val jobs = mutableListOf<Job>()

    fun addNewJob(jobId: String, address: String, position: String): Boolean {
        // Check if job ID already exists
        if (jobs.any { it.jobId.equals(jobId, ignoreCase = true) }) {
            return false
        }

        val newJob = Job(jobId, address, position)
        jobs.add(newJob)
        return true
    }

    fun printAllJobs() {
        if (jobs.isEmpty()) {
            println("\nNo jobs available. Add jobs first.")
            return
        }

        println("\n=== ALL JOBS ===")
        jobs.forEach { println(it) }
        println("Total jobs: ${jobs.size}")
    }

    fun deleteJob(jobId: String): Boolean {
        val jobToRemove = jobs.find { it.jobId.equals(jobId, ignoreCase = true) }
        return if (jobToRemove != null) {
            jobs.remove(jobToRemove)
            true
        } else {
            false
        }
    }

    fun hasJobs(): Boolean = jobs.isNotEmpty()
}