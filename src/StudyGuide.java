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
    ListNode current = head; 
    
    while (current != null) {
      if (index % 2 == 1) {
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
    ListNode current = head;
    //int max = Integer.MIN_VALUE;

    while (current.next.next.next != null) {
      current = current.next;
    }

    int first = current.data;
    int second = current.next.data;
    int third = current.next.next.data;

    return Math.max(first, Math.max(second, third));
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

      if (root.left == null && root.right == null) {
        if (root.data % 2 == 0) {
          return root.data; 
        }

        return 0;
      }

      int left = sumEvenLeaves(root.left);
      int right = sumEvenLeaves(root.right);

      return left + right;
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

    int left = sumOddBranches(root.left);
    int right = sumOddBranches(root.right);

    if (root.left != null || root.right != null) {
      if (root.data % 2 != 0) {
        return root.data + left + right;
      }
    }

    

    return left + right;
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
    ListNode current = head; 
    HashMap<Integer, Integer> counter = new HashMap<>();

    while (current != null) {
      if (counter.containsKey(current.data)) {
        counter.put(current.data, counter.get(current.data) + 1);
      } else {
        counter.put(current.data, 1);
      }

      current = current.next;
    }

    return counter;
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
    ListNode current = head; 
    int minList = head.data;
    int maxList = head.data; 

    while (current != null) {
      if (current.data < minList) minList = current.data; 
      if (current.data > maxList) maxList = current.data; 
      current = current.next;
    }

    int listRange = maxList - minList;
    int treeMin = helperMin(root);
    int treeMax = helperMax(root);
    int mapRange = treeMax - treeMin;

    return listRange > mapRange ? "list" : "tree";
  }

  private static int helperMin(TreeNode root) {
    if (root == null) return Integer.MAX_VALUE;
    int leftMin = helperMin(root.left);
    int rightMin = helperMin(root.right);
    int min = root.data;
    min = Math.min(rightMin, min);
    min = Math.min(leftMin, min);
    return min;
  }
  private static int helperMax(TreeNode root) {
    if (root == null) return Integer.MIN_VALUE;
    int leftMax = helperMax(root.left);
    int rightMax = helperMax(root.right);
    int max = root.data;
    max = Math.max(rightMax, max);
    max = Math.max(leftMax, max);
    return max;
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
    ListNode current = head;
    int sum = 0;
    int count = 0;
    while (current != null) {
      sum += current.data;
      count++;
      current = current.next;
    }

    double listAverage = sum / count; 
    int treeSum = treeSum(root);
    int treeCount = treeCount(root);
    double treeAverage = treeSum / treeCount;

    return listAverage > treeAverage ? "list" : "tree";
  }

  private static int treeSum(TreeNode root) {
    if (root == null) return 0;
    int leftSum = treeSum(root.left);
    int rightSum = treeSum(root.right);

    int sum = leftSum + rightSum;
    return sum + root.data;
  }

  private static int treeCount(TreeNode root) {
    if (root == null) return 0;
    int leftCount = treeCount(root.left);
    int rightCount = treeCount(root.right);
    return 1 + leftCount + rightCount;
  }
}