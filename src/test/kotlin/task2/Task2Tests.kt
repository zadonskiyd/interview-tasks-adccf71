package task2

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
/**
 * Story
 *    POTUS thinks he is all alone in the White House on Christmas Eve.
 *    But is he?
 *    The White House has a wall-penetrating radar security system that sees everything.
 * Kata Task
 *    Process the radar image.
 *    Return true if POTUS really is home alone.
 *
 * Legend
 * # - walls
 * X - POTUS
 * o - elves
 *
 * Notes
 *    The house corners are square only
 *    The radar can also see into nearby buildings
 */
class Task2Tests {

  @Test
  fun `test 1`() {
    assertEquals(
      true,
      Task2.allAlone(
        arrayOf(
          "  o                o        #######".toCharArray(),
          "###############             #     #".toCharArray(),
          "#             #        o    #     #".toCharArray(),
          "#  X          ###############     #".toCharArray(),
          "#                                 #".toCharArray(),
          "###################################".toCharArray()
        )
      )
    )
  }

  @Test
  fun `test 2`() {
    assertEquals(
      false,
      Task2.allAlone(
        arrayOf(
          "#################             ".toCharArray(),
          "#     o         #   o         ".toCharArray(),
          "#          ######        o    ".toCharArray(),
          "####       #                  ".toCharArray(),
          "   #       ###################".toCharArray(),
          "   #                         #".toCharArray(),
          "   #                  X      #".toCharArray(),
          "   ###########################".toCharArray()
        )
      )
    )
  }

  @Test
  fun `test 3`() {
    assertEquals(
      true,
      Task2.allAlone(
        arrayOf(
          "############                  ".toCharArray(),
          "#          #                  ".toCharArray(),
          "#   o      #      ############".toCharArray(),
          "#          #      #          #".toCharArray(),
          "############      #     X    #".toCharArray(),
          "                  #          #".toCharArray(),
          "                  ############".toCharArray(),
          "".toCharArray()
        )
      )
    )
  }
}