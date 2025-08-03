fun main() {
    val temp = TemporaryStaff("Bhagya", 101, 6)
    val perm = PermanentStaff("Mindi", 102, "HR")

    temp.showDetails()
    temp.workType()

    println()

    perm.showDetails()
    perm.benefits()
}
