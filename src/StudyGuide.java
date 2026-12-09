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
    if (head == null) return 0;

    int index = 0;
    int sum = 0;
    ListNode current = head;

    while (current != null) {
      if (index % 2 != 0) {
        sum += current.data;
      }

      index++;
      current = current.next;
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

    int length = 0;
    ListNode current = head;

    while (current != null) {
      length++;
      current = current.next;
    }

    current = head;

    for(int i = 0; i < length - 3; i++) {
      current = current.next;
    }

    int largest = Integer.MIN_VALUE; // had to change this from 0 -> MIN_VALUE

    while (current != null) {
      if (current.data > largest) {
        largest = current.data;
      }
      current = current.next;
    }

    return largest;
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
      if (root == null) return 0; 
      // forgot return value on paper
      // and changed node -> root from paper

      int sum = 0;

      if (root.left == null && root.right == null) {
        if (root.data % 2 == 0) {
          sum += root.data;
        }
      }

      int leftTree = sumEvenLeaves(root.left);
      int rightTree = sumEvenLeaves(root.right);

      return sum + leftTree + rightTree;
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
    if (root == null) return 0;

    int sum = 0;

    if (root.left != null || root.right != null) { // changed from "&&" to "||" operator from paper
      if (root.data % 2 != 0) {
        sum += root.data;
      }
    }

    int leftTree = sumOddBranches(root.left);
    int rightTree = sumOddBranches(root.right);

    return sum + leftTree + rightTree;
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
    HashMap<Integer, Integer> counts = new HashMap<>(); // put the brackets the wrong way on paper

    if (head == null) return counts;

    ListNode current = head;

    while (current != null) {
      if (counts.containsKey(current.data)) { // changed ".contains" -> ".containsKey" from paper
        counts.put(current.data, counts.get(current.data) + 1);
      } else {
        counts.put(current.data, 1);
      }

      current = current.next; // forgot to move current on paper
    }

    return counts;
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
    int min = head.data;
    int max = head.data;
    ListNode current = head;

    while (current != null) {
      if (current.data < min) min = current.data;
      if (current.data > max) max = current.data;
      current = current.next;
    }

    int listRange = max - min;

    int treeRange = maxTree(root) - minTree(root);

    return listRange > treeRange ? "list" : "tree";
  }

  //min
  // changed intial return value from 0 -> MAX_VALUE
  // removed if statement
  private static int minTree(TreeNode root) {
    if (root == null) return Integer.MAX_VALUE; 
    int leftTree = minTree(root.left);
    int rightTree = minTree(root.right);
    return Math.min(root.data, Math.min(leftTree, rightTree));
  }

  //max
  private static int maxTree(TreeNode root) {
    if (root == null) return Integer.MIN_VALUE;
    int leftTree = maxTree(root.left);
    int rightTree = maxTree(root.right);
    return Math.max(root.data, Math.max(leftTree, rightTree));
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
    int listSum = 0;
    int listCount = 0;
    ListNode current = head;

    while (current != null) {
      listSum += current.data;
      listCount++;
      current = current.next;
    }

    // forgot to put (double)
    double listAvg = (double) listSum / listCount;
    double treeAvg = (double) treeSum(root) / treeCount(root);

    return listAvg > treeAvg ? "list" : "tree";
  }

  // simplified this from paper
  private static int treeSum(TreeNode root) {
    if (root == null) return 0;
    int leftTree = treeSum(root.left);
    int rightTree = treeSum(root.right);
    return root.data + leftTree + rightTree;
  }

  // simplified this from paper
  private static int treeCount(TreeNode root) {
    if (root == null) return 0;
    int leftTree = treeCount(root.left);
    int rightTree = treeCount(root.right);
    return 1 + leftTree + rightTree;
    }
}