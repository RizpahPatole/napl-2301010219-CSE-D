
data class Course(
    val id: Int,
    val name: String,
    val category: String,
    val fee: Double,
    val instructor: String?,
    val availableSeats: Int?
)

fun Course.isAvailable(): Boolean {
    return (availableSeats ?: 0) > 0
}

fun Course.displayDetails(): String {
    return """
        Course ID: $id
        Course Name: $name
        Category: $category
        Fee: Rs. $fee
        Instructor: ${instructor ?: "Not Assigned"}
        Available Seats: ${availableSeats ?: 0}
    """.trimIndent()
}


class CourseCatalog {
    val courses = mutableListOf<Course>()

    fun course(
        id: Int,
        name: String,
        category: String,
        fee: Double,
        instructor: String?,
        availableSeats: Int?
    ) {
        courses.add(
            Course(id, name, category, fee, instructor, availableSeats)
        )
    }
}

fun courseCatalog(block: CourseCatalog.() -> Unit): CourseCatalog {
    val catalog = CourseCatalog()
    catalog.block()
    return catalog
}

fun main() {

    println("====================================")
    println("   COURSE REGISTRATION SYSTEM")
    println("====================================")

    val catalog = courseCatalog {

        course(1, "Kotlin Programming", "Programming",
            2500.0, "Rahul Sharma", 10)

        course(2, "Python Programming", "Programming",
            3000.0, "Anita Verma", 5)

        course(3, "Data Analytics", "Analytics",
            3500.0, "Neha Singh", 8)

        course(4, "Machine Learning", "Data Science",
            4000.0, null, 0)

        course(5, "Web Development", "Development",
            2800.0, "Amit Kumar", null)
    }

    val courses = catalog.courses

   
    println("\n--- ALL COURSES ---")

    courses.forEach {
        println(it.displayDetails())
        println("--------------------")
    }

    println("\n--- MAP: COURSE NAMES ---")

    val courseNames = courses.map { it.name }
    println(courseNames)

    println("\n--- FILTER: AVAILABLE COURSES ---")

    val availableCourses = courses.filter {
        it.isAvailable()
    }

    availableCourses.forEach {
        println(it.name)
    }

    println("\n--- REDUCE: TOTAL COURSE FEES ---")

    val totalFees = courses.map { it.fee }.reduce { total, fee ->
        total + fee
    }

    println("Total Fees: Rs. $totalFees")

   
    println("\n--- GROUP BY: COURSES BY CATEGORY ---")

    val groupedCourses = courses.groupBy { it.category }

    groupedCourses.forEach { (category, courseList) ->
        println("$category: ${courseList.map { it.name }}")
    }

    println("\n--- EXTENSION FUNCTIONS ---")

    courses.forEach {
        println("${it.name} -> Available: ${it.isAvailable()}")
    }

    println("\n--- COURSE DETAILS USING EXTENSION ---")
    println(courses[0].displayDetails())

    println("\n====================================")
    println("       PROGRAM COMPLETED")
    println("====================================")
}