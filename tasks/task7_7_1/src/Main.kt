// Task 7.7.1: display statistics for a data file

fun main(args: Array<String>) {
    if (args.isEmpty()) {
        println("Usage: provide the name of a data file")
        return
    }

    displayStats(readData(args[0]))
}
