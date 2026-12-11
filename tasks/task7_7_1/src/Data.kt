// Task 7.7.1: reading data from a file

import java.io.File

fun readData(filename: String) = buildList {
    File(filename).forEachLine { line ->
        if (line.isNotBlank()) add(line.trim().toFloat())
    }
}
