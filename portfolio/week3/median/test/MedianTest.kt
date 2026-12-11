// COMP2850 Portfolio: Week 3
// Tests for median()

import io.kotest.core.spec.style.FreeSpec
import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.shouldBe
import io.kotest.matchers.floats.plusOrMinus

const val tolerance = 0.000001f

@Suppress("Unused")
class MedianTest : FreeSpec({
    "Exception when size=0" {
        shouldThrow<IllegalArgumentException> {
            median(listOf())
        }
    }

    "Median of 1 element is that element" {
        median(listOf(7f)) shouldBe (7f plusOrMinus tolerance)
    }

    "Median of 2 elements (unordered) is their average" {
        median(listOf(8f, 2f)) shouldBe (5f plusOrMinus tolerance)
    }

    "Median of 3 shuffled elements is the middle after sorting" {
        median(listOf(10f, 2f, 4f)) shouldBe (4f plusOrMinus tolerance)
    }

    "Median of 4 shuffled elements is the average of the middle two" {
        median(listOf(9f, 1f, 7f, 3f)) shouldBe (5f plusOrMinus tolerance)
    }
})
