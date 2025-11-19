package task2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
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
  public void test1() {
    char[][] house = {
            "  o                o        #######".toCharArray(),
            "###############             #     #".toCharArray(),
            "#             #        o    #     #".toCharArray(),
            "#  X          ###############     #".toCharArray(),
            "#                                 #".toCharArray(),
            "###################################".toCharArray()
    };
    assertEquals(true, Task2.allAlone(house));
  }

  @Test
  public void test2() {
    char[][] house = {
            "#################             ".toCharArray(),
            "#     o         #   o         ".toCharArray(),
            "#          ######        o    ".toCharArray(),
            "####       #                  ".toCharArray(),
            "   #       ###################".toCharArray(),
            "   #                         #".toCharArray(),
            "   #                  X      #".toCharArray(),
            "   ###########################".toCharArray()
    };
    assertEquals(false, Task2.allAlone(house));
  }

  @Test
  public void test3() {
    char[][] house = {
            "############                  ".toCharArray(),
            "#          #                  ".toCharArray(),
            "#   o      #      ############".toCharArray(),
            "#          #      #          #".toCharArray(),
            "############      #     X    #".toCharArray(),
            "                  #          #".toCharArray(),
            "                  ############".toCharArray(),
            "".toCharArray()
    };
    assertEquals(true, Task2.allAlone(house));
  }
}