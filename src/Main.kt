import service.JobService
import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    val jobService = JobService()

    var running = true

    while (running) {
        showMenu()

        when (scanner.nextLine().trim()) {
            "1" -> addNewJob(scanner, jobService)
            "2" -> printAllJobs(jobService)
            "3" -> deleteJob(scanner, jobService)
            "4" -> {
                running = false
                println("\nExiting program. Goodbye!")
            }
            else -> println("\n✗ Invalid choice. Please enter 1-4.")
        }
    }

    scanner.close()
}

private fun showMenu() {
    println("\nMENU OPTIONS:")
    println("1. Add new job")
    println("2. Print all jobs")
    println("3. Delete job")
    println("4. Exit")
    println("-".repeat(40))
    print("Enter your choice [1-4]: ")
}

private fun addNewJob(scanner: Scanner, jobService: JobService) {
    println("ADD NEW JOB")

    print("Enter Job ID: ")
    val jobId = scanner.nextLine().trim()
    if (jobId.isEmpty()) {
        println("✗ Job ID cannot be empty!")
        return
    }

    print("Enter Job Address: ")
    val address = scanner.nextLine().trim()
    if (address.isEmpty()) {
        println("✗ Address cannot be empty!")
        return
    }

    print("Enter Job Position: ")
    val position = scanner.nextLine().trim()
    if (position.isEmpty()) {
        println("✗ Position cannot be empty!")
        return
    }

    if (jobService.addNewJob(jobId, address, position)) {
        println("✓ Job '$jobId' added successfully!")
    } else {
        println("✗ Error: Job ID '$jobId' already exists!")
    }
}

private fun printAllJobs(jobService: JobService) {
    println("ALL JOBS")
    jobService.printAllJobs()
}

private fun deleteJob(scanner: Scanner, jobService: JobService) {
    println("DELETE JOB")

    if (!jobService.hasJobs()) {
        println("No jobs to delete. Add jobs first.")
        return
    }

    print("Enter Job ID to delete: ")
    val jobId = scanner.nextLine().trim()

    if (jobId.isEmpty()) {
        println("✗ Job ID cannot be empty!")
        return
    }

    if (jobService.deleteJob(jobId)) {
        println("✓ Job '$jobId' deleted successfully!")
    } else {
        println("✗ Error: Job ID '$jobId' not found!")
    }
}