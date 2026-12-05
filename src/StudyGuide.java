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

  // FIX: changed head.data to idx and incremented idx outside of while loop
  public static int sumOddIndexes(ListNode head) {
    if (head == null) return 0;

    int idx = 0;
    int sum = 0;

    while (head != null) {
      if (idx % 2 != 0) {
        sum += head.data;
      }
      
      idx++;
      head = head.next;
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

  // FIX: No fix necessary
  public static int maxOfLastThree(ListNode head) {
    int largest = Integer.MIN_VALUE;
    ListNode current = head;
    int nodeCount = 0;

    while(current != null) {
      nodeCount++;
      current = current.next;
    }

    for (int i = 1; i <= nodeCount; i++) {
      if (i >= nodeCount - 2) {
        if (largest < head.data) {
          largest = head.data;
        }
      }

      head = head.next;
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

  // FIX: No fix necessary
  // NOTE: Paper code was correct in the first place; incorrectly copied to VS Code
  public static int sumEvenLeaves(TreeNode root) {
    if (root == null) return 0;

    int sum = 0;

    return traverse(root, sum);
  }

  private static int traverse(TreeNode root, int sum) {
    if (root == null) return 0;

    if (root.left == null && root.right == null) {
      if (root.data % 2 == 0) {
        sum += root.data;
      }
    }

    return traverse(root.left, sum) + traverse(root.right, sum) + sum;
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

  // FIX: Moved sum declaration inside the traverse method, removing need to pass it into the method; 
  // sum was being counted multiple times
  public static int sumOddBranches(TreeNode root) {
    return traverse_sumOddBranches(root);
  }
  
  private static int traverse_sumOddBranches(TreeNode root) {
    if (root == null) return 0;
    
    int sum = 0;
    if (root.data % 2 != 0) {
      if (root.left != null && root.right != null) {
        sum += root.data;
      } else if (root.left != null && root.right == null) {
        sum += root.data;
      } else if (root.left == null && root.right != null) {
        sum += root.data;
      }
    }

    return traverse_sumOddBranches(root.left) + traverse_sumOddBranches(root.right) + sum;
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

  // FIX: No fix necessary
  public static Map<Integer, Integer> countOccurrences(ListNode head) {
    Map<Integer, Integer> numCount = new HashMap<>();

    while (head != null) {
      if (numCount.get(head.data) == null) {
        numCount.put(head.data, 1);
      } else {
        numCount.put(head.data, numCount.get(head.data) + 1);
      }

      head = head.next;
    }

    return numCount;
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

  // FIX: No fix necessary
  // NOTE: Paper code was correct in the first place; incorrectly copied to VS Code
  public static String higherRange(ListNode head, TreeNode root) {
    int listMin = Integer.MAX_VALUE;
    int listMax = Integer.MIN_VALUE;

    while (head != null) {
      if (listMin > head.data) {
        listMin = head.data;
      }

      if (listMax < head.data) {
        listMax = head.data;
      }

      head = head.next;
    }

    int listRange = listMax - listMin;
    
    int treeRange = getTreeRange(root);

    if (listRange > treeRange) {
      return "list";
    } else if (listRange < treeRange) {
      return "tree";
    }

    return "";
  }

  private static int getTreeRange(TreeNode root) {
    int treeMin = Integer.MAX_VALUE;
    int treeMax = Integer.MIN_VALUE;
    return getMax(root, treeMax) - getMin(root, treeMin);
  }

  private static int getMax(TreeNode root, int treeMax) {
    if (root == null) return treeMax;

    int maxLeft = getMax(root.left, treeMax);
    int maxRight = getMax(root.right, treeMax);

    if (treeMax < root.data) treeMax = root.data;
    if (treeMax < maxLeft) treeMax = maxLeft;
    if (treeMax < maxRight) treeMax = maxRight;

    return treeMax;
  }

  private static int getMin(TreeNode root, int treeMin) {
    if (root == null) return treeMin;

    int minLeft = getMin(root.left, treeMin);
    int minRight = getMin(root.right, treeMin);

    if (treeMin > root.data) treeMin = root.data;
    if (treeMin > minLeft) treeMin = minLeft;
    if (treeMin > minRight) treeMin = minRight;

    return treeMin;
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

  // FIX: No fix necessary
  public static String higherAverage(ListNode head, TreeNode root) {
    int listSum = 0;
    int listCount = 0;

    while(head != null) {
      listSum += head.data;
      listCount++;

      head = head.next;
    }

    double listAvg = 1.0 * listSum / listCount;
    double treeAvg = 1.0 * getTreeSum(root) / getTreeSize(root);

    if (listAvg > treeAvg) return "list";
    if (listAvg < treeAvg) return "tree";
    return "";
  }

  private static int getTreeSum(TreeNode root) {
    int treeSum = 0;
    treeSum = treeSumTraverse(root, treeSum);
    return treeSum;
  }

  private static int treeSumTraverse(TreeNode root, int treeSum) {
    if (root == null) return 0;
    int leftSum = treeSumTraverse(root.left, treeSum);
    int rightSum = treeSumTraverse(root.right, treeSum);
    int parentSum = root.data;
    treeSum = leftSum + rightSum + parentSum;
    return treeSum;
  }

  private static int getTreeSize(TreeNode root) {
    int treeSize = 0;
    treeSize = treeSizeTraverse(root, treeSize);
    return treeSize;
  }

  private static int treeSizeTraverse(TreeNode root, int treeSize) {
    if (root == null) return treeSize;
    int leftChild = treeSizeTraverse(root.left, treeSize);
    int rightChild = treeSizeTraverse(root.right, treeSize);
    int parent = 1;
    treeSize = leftChild + rightChild + parent;
    return treeSize;
  }
}