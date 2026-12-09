import java.util.HashMap;
import java.util.Map;

/**
 * Each method below corresponds to one problem on the study guide.
 * Replace the body of each method with your solution. Attempt each
 * problem on paper first!
 */
public class StudyGuide {

  /**
   * Returns the sum of all the elements in the list at odd indexes.
   * The head is at index 0.
   *
   * Example:
   * 4 -> 8 -> 15 -> 16 -> 23 -> 42 -> 11 -> 29 -> 34
   * returns 95 (8 + 16 + 42 + 29)
   *
   * @param head the head of a linked list of integers; will not be null
   * @return the sum of the elements at odd indexes, or 0 if there are none
   */
  public static int sumOddIndexes(ListNode head) {
    int index = 0;
    int sum = 0;
    //c is short for current << as is written on paper
    ListNode c = head;
    while (c != null) {
      if (index % 2 != 0) {
        sum += c.data;
      }
      index++;
      c = c.next;
    }
    return sum;
  }

  /**
   * Returns the largest of only the last 3 values of the list.
   *
   * Example:
   * 7 -> 3 -> 19 -> 21 -> 14 -> 33 -> 8 -> 26 -> 11 -> 5
   * returns 26 (the last 3 values are 26, 11, 5)
   *
   * @param head the head of a linked list of integers; the list will
   *             contain at least 4 values
   * @return the largest of the last 3 values in the list
   */
  public static int maxOfLastThree(ListNode head) {
    if (head == null) return 0;
    ListNode c = head;
    int count = 0;
    while (c != null) {
      count++;
      c = c.next;
    }
    c = head;
    int index = 0;
    while (index != count - 3) {
      c = c.next;
      index++;
    }
    int max = c.data;
    while (c != null) {
      if (c.data > max) {
        max = c.data;
      }
      c = c.next;
    }
    return max;
  }

  /**
   * Returns the sum of the leaf nodes with even values in the tree.
   * Odd nodes and branch nodes are not included.
   *
   * Example:
   *            12
   *          /    \
   *         6      18
   *        / \    /  \
   *       4   8  16   20
   *      /              \
   *     3                22
   * returns 46 (8 + 16 + 22)
   *
   * @param root the root of a binary tree of integers; will not be null
   * @return the sum of the even-valued leaf nodes, or 0 if there are none
   */
  public static int sumEvenLeaves(TreeNode root) {
    int sum = 0;
    if (root == null) {return 0;}
    if (root.left == null && root.right == null && root.data % 2 == 0) {
      sum += root.data;
    }
    //note: l is short for left, r is short for right << as is written on paper
    int l = sumEvenLeaves(root.left);
    int r = sumEvenLeaves(root.right);
    sum += l + r;
    return sum;
  }

  /**
   * Returns the sum of the branch nodes with odd values in the tree.
   * Even nodes and leaf nodes are not included.
   *
   * Example:
   *            15
   *          /    \
   *         9      4
   *        / \    /  \
   *       8   11 21   30
   *      / \       \
   *     2   6       23
   * returns 45 (15 + 9 + 21)
   *
   * @param root the root of a binary tree of integers; will not be null
   * @return the sum of the odd-valued branch nodes, or 0 if there are none
   */
  public static int sumOddBranches(TreeNode root) {
    int sum = 0;
    if (root == null) return 0;
    if (root.data % 2 != 0 && (root.left != null || root.right != null)) {
      sum += root.data;
    }
    int l = sumOddBranches(root.left);
    int r = sumOddBranches(root.right);
    sum += l + r;
    return sum;
  }

  /**
   * Returns a map containing each value in the list along with the
   * number of times it shows up.
   *
   * Example:
   * 4 -> 34 -> 4 -> 16 -> 4 -> 16 -> 29 -> 8 -> 8
   * returns { 4: 3, 8: 2, 16: 2, 29: 1, 34: 1 } (order is unimportant)
   *
   * @param head the head of a linked list of integers; will not be null
   * @return a map from each value in the list to its number of occurrences
   */
  public static Map<Integer, Integer> countOccurrences(ListNode head) {
    //create hashmap to put ints
    //key is val from linked list, and value is occurrence
    //if key doesn't exist, add it to map, value is 1, else getKey + 1; 
    Map<Integer, Integer> myMap = new HashMap<>();
    if (head == null) return null;
    ListNode c = head;
    while (c != null) {
      if (!myMap.containsKey(c.data)) {
        myMap.put(c.data, 1);
        } else {
          myMap.put(c.data, myMap.get(c.data) + 1);
      }
      c = c.next;
    }
    return myMap;
  }

  /**
   * Returns which has a higher range: the given linked list or the given
   * tree. The range of a data structure is the difference between its
   * highest value and its lowest value.
   *
   * Example:
   * List: 7 -> 8 -> -2 -> 9 -> 21        (range 21 - -2 = 23)
   * Tree:          12
   *              /    \
   *             6      18
   *            / \    /
   *           4   16 8                   (range 18 - 4 = 14)
   * returns "list"
   *
   * @param head the head of a linked list of integers; will not be null
   * @param root the root of a binary tree of integers; will not be null
   * @return "list" if the list has a higher range, "tree" if the tree
   *         has a higher range (there will not be a tie)
   */
  public static String higherRange(ListNode head, TreeNode root) {
    int smallest = head.data;
    int largest = head.data;
    ListNode c = head;
    while (c != null) {
      if (c.data < smallest) {
        smallest = c.data;
      }
      if (c.data > largest) {
        largest = c.data;
      }
      c = c.next;
    }
    //Determine the ranges
    int lRange = Math.abs(largest - smallest);
    int tRange = Math.abs(largestTN(root) - smallestTN(root));
    if (lRange > tRange) {
      return "list";
    }
    return "tree";
  }
  private static int smallestTN(TreeNode root) {
    if (root == null) return Integer.MAX_VALUE;
    int smallest = root.data;
    int l = smallestTN(root.left);
    int r = smallestTN(root.right);
    if (l < smallest) smallest = l;
    if (r < smallest) smallest = r;
    return smallest;
  }
  private static int largestTN(TreeNode root) {
    if (root == null) return Integer.MIN_VALUE;
    int largest = root.data;
    int l = largestTN(root.left);
    int r = largestTN(root.right);
    if (l > largest) largest = l;
    if (r > largest) largest = r;
    return largest;
  }

  /**
   * Returns which has a higher average value: the given linked list or
   * the given tree.
   *
   * Example:
   * List: 7 -> 8 -> -2 -> 9 -> 21        (average 43 / 5 = 8.6)
   * Tree:          12
   *              /    \
   *             6      18
   *            / \    /
   *           4   8  16                  (average 64 / 6 = 10.67)
   * returns "tree"
   *
   * @param head the head of a linked list of integers; will not be null
   * @param root the root of a binary tree of integers; will not be null
   * @return "list" if the list has a higher average, "tree" if the tree
   *         has a higher average (there will not be a tie)
   */
  public static String higherAverage(ListNode head, TreeNode root) {
    int sum = 0;
    int count = 0;
    ListNode c = head;
    while (c != null) {
      sum += c.data;
      count++;
      c = c.next;
    }
    double listAvg = (double) sum / count;
    double treeAvg = (double) treeSum(root) / treeCount(root);
    if (listAvg > treeAvg) {
      return "list";
    }
    return "tree";
  }
  private static int treeCount(TreeNode root) {
    if (root == null) return 0;
    int l = treeCount(root.left);
    int r = treeCount(root.right);
    return 1 + l + r;
  }
  private static int treeSum(TreeNode root) {
    if (root == null) return 0;
    int sum = root.data;
    int l = treeSum(root.left);
    int r = treeSum(root.right);
    sum += l + r;
    return sum;
  }
}