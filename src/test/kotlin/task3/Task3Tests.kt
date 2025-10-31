package task3

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test


/**
 * Write a function called sumIntervals/sum_intervals that accepts an array of intervals,
 * and returns the sum of all the interval lengths. Overlapping intervals should only be counted once.
 *
 * Intervals
 * Intervals are represented by a pair of integers in the form of an array. The first value of the interval will
 * always be less than the second value.
 * Interval example: [1, 5] is an interval from 1 to 5. The length of this interval is 4.
 *
 * Overlapping Intervals
 * List containing overlapping intervals:
 *
 * [
 *    [1, 4],
 *    [7, 10],
 *    [3, 5]
 * ]
 * The sum of the lengths of these intervals is 7. Since [1, 4] and [3, 5] overlap, we can treat the interval as [1, 5], which has a length of 4.
 *
 * Examples:
 * sumIntervals( [
 *    [1, 2],
 *    [6, 10],
 *    [11, 15]
 * ] ) => 9
 *
 * sumIntervals( [
 *    [1, 4],
 *    [7, 10],
 *    [3, 5]
 * ] ) => 7
 *
 * sumIntervals( [
 *    [1, 5],
 *    [10, 20],
 *    [1, 6],
 *    [16, 19],
 *    [5, 11]
 * ] ) => 19
 *
 * sumIntervals( [
 *    [0, 20],
 *    [-100000000, 10],
 *    [30, 40]
 * ] ) => 100000030
 */
class Task3Tests {

  @Test
  fun shouldHandleEmptyIntervals() {
    assertEquals(0, Task3.sumIntervals(arrayOf()))
    assertEquals(
      0, Task3.sumIntervals(
        arrayOf(
          intArrayOf(4, 4),
          intArrayOf(6, 6),
          intArrayOf(8, 8)
        )
      )
    )
  }

  @Test
  fun shouldAddDisjoinedIntervals() {
    assertEquals(
      9, Task3.sumIntervals(
        arrayOf(
          intArrayOf(1, 2),
          intArrayOf(6, 10),
          intArrayOf(11, 15)
        )
      )
    )
    assertEquals(
      11, Task3.sumIntervals(
        arrayOf(
          intArrayOf(4, 8),
          intArrayOf(9, 10),
          intArrayOf(15, 21)
        )
      )
    )
    assertEquals(
      7, Task3.sumIntervals(
        arrayOf(
          intArrayOf(-1, 4),
          intArrayOf(-5, -3)
        )
      )
    )
    assertEquals(
      78,
      Task3.sumIntervals(
        arrayOf(
          intArrayOf(-245, -218),
          intArrayOf(-194, -179),
          intArrayOf(-155, -119)
        )
      )
    )
  }

  @Test
  fun shouldHandleLargeIntervals() {
    assertEquals(2000000000, Task3.sumIntervals(arrayOf(intArrayOf(-1000000000, 1000000000))))
    assertEquals(
      100000030,
      Task3.sumIntervals(
        arrayOf(
          intArrayOf(0, 20),
          intArrayOf(-100000000, 10),
          intArrayOf(30, 40)
        )
      )
    )
  }

  @Test
  fun shouldAddAdjacentIntervals() {
    assertEquals(
      54, Task3.sumIntervals(
        arrayOf(
          intArrayOf(1, 2),
          intArrayOf(2, 6),
          intArrayOf(6, 55)
        )
      )
    )
    assertEquals(
      23, Task3.sumIntervals(
        arrayOf(
          intArrayOf(-2, -1),
          intArrayOf(-1, 0),
          intArrayOf(0, 21)
        )
      )
    )
  }

  @Test
  fun shouldAddOverlappingIntervals() {
    assertEquals(
      7, Task3.sumIntervals(
        arrayOf(
          intArrayOf(1, 4),
          intArrayOf(7, 10),
          intArrayOf(3, 5)
        )
      )
    )
    assertEquals(
      6, Task3.sumIntervals(
        arrayOf(
          intArrayOf(5, 8),
          intArrayOf(3, 6),
          intArrayOf(1, 2)
        )
      )
    )
    assertEquals(
      19,
      Task3.sumIntervals(
        arrayOf(
          intArrayOf(1, 5),
          intArrayOf(10, 20),
          intArrayOf(1, 6),
          intArrayOf(16, 19),
          intArrayOf(5, 11)
        )
      )
    )
  }

  @Test
  fun shouldHandleMixedIntervals() {
    assertEquals(
      13,
      Task3.sumIntervals(arrayOf(intArrayOf(2, 5), intArrayOf(-1, 2), intArrayOf(-40, -35), intArrayOf(6, 8)))
    )
    assertEquals(
      1234,
      Task3.sumIntervals(
        arrayOf(
          intArrayOf(-7, 8),
          intArrayOf(-2, 10),
          intArrayOf(5, 15),
          intArrayOf(2000, 3150),
          intArrayOf(-5400, -5338)
        )
      )
    )
    assertEquals(
      158,
      Task3.sumIntervals(
        arrayOf(
          intArrayOf(-101, 24),
          intArrayOf(-35, 27),
          intArrayOf(27, 53),
          intArrayOf(-105, 20),
          intArrayOf(-36, 26),
        )
      )
    )
  }
}

