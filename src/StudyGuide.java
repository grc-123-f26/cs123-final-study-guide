import java.util.Map;
import java.util.HashMap;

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
    int sum = 0;
    int index = 0;
    ListNode current = head;

    while(current != null)
    {
      if(index % 2 != 0)
      {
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

    while(current.next.next.next != null)
    {
      current = current.next;
    }

    int largest = current.data;

    if(current.next.data > largest)
    {
      largest = current.next.data;
    }

    if(current.next.next.data > largest)
    {
      largest = current.next.next.data;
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
    if(root == null) return 0;

    if(root.left == null && root.right == null)
    {
      if(root.data % 2 == 0)
      {
        return root.data;
      }
    }
    return sumEvenLeaves(root.left) + sumEvenLeaves(root.right);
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
    if(root == null) return 0;

    if(root.left != null || root.right != null)
    {
      if(root.data % 2 != 0)
      {
        return root.data + sumOddBranches(root.left) + sumOddBranches(root.right);
      }
    }
    return sumOddBranches(root.left) + sumOddBranches(root.right);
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
    Map<Integer, Integer> count = new HashMap<>();
    ListNode current = head;

    while(current != null)
    {
      int num = current.data;
      if(count.containsKey(num))
      {
        count.put(num, count.get(num) + 1);
      }
      else
      {
        count.put(num, 1);
      }
      current = current.next;
    }
    return count;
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
    int listLowest = head.data;
    int listHighest = head.data;
    ListNode current = head;

    while(current != null)
    {
      if(current.data > listHighest)
      {
        listHighest = current.data;
      }

      if(current.data < listLowest)
      {
        listLowest = current.data;
      }
      current = current.next;
    }

    int listRange = listHighest - listLowest;

    int treeLowest = treeLowest(root);
    int treeHighest = treeHighest(root);
    int treeRange = treeHighest - treeLowest;

    if(listRange > treeRange)
    {
      return "list";
    }

    else if(treeRange > listRange)
    {
      return "tree";
    }

    return "equal";
  }

    public static int treeLowest(TreeNode node)
    {
      if(node == null) return Integer.MAX_VALUE;

      int lowest = node.data;
      int leftLowest = treeLowest(node.left);
      if(leftLowest < lowest)
      {
        lowest = leftLowest;
      }

      int rightLowest = treeLowest(node.right);
      if(rightLowest < lowest)
      {
        lowest = rightLowest;
      }
      return lowest;
    }

    public static int treeHighest(TreeNode node)
    {
      if(node == null) return Integer.MIN_VALUE;
      int highest = node.data;
      int leftHighest = treeHighest(node.left);
      if(leftHighest > highest)
      {
        highest = leftHighest;
      }

      int rightHighest = treeHighest(node.right);
      if(rightHighest > highest)
      {
        highest = rightHighest;
      }
      return highest;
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
    while(current != null)
    {
      listSum += current.data;
      listCount++;
      current = current.next;
    }

    double listAverage =(double) listSum / listCount;

    int treeSum = treeSum(root);
    int treeCount = treeCount(root);
    double treeAverage = (double) treeSum / treeCount;

    if(listAverage > treeAverage)
    {
      return "list";
    }
    
    else
    {
      return "tree";
    }
  }

    public static int treeSum(TreeNode node)
    {
      if(node == null) return 0;
      int leftSum = treeSum(node.left);
      int rightSum = treeSum(node.right);
      return node.data + leftSum + rightSum;
    }

    public static int treeCount(TreeNode node)
    {
      if(node == null) return 0;
      int leftCount = treeCount(node.left);
      int rightCount = treeCount(node.right);
      return 1 + leftCount + rightCount;
    }
}