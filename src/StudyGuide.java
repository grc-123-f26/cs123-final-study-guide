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
    int index = 0;
    ListNode current = head;
    int sum = 0;
    while (current != null){
      if(index % 2 != 0) sum += current.data;
      index ++;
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
    int largest = Integer.MIN_VALUE;
    while(current.next.next.next != null){
      current = current.next;
    }
    while (current != null){
      if(current.data > largest) largest = current.data;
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
      if(root == null) return 0;
      int leftSum = sumEvenLeaves(root.left);
      int rightSum = sumEvenLeaves(root.right);
      if(root.right == null && root.left == null){
        if(root.data % 2 == 0) return root.data;
      }
      return leftSum + rightSum;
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
    int leftSum = sumOddBranches(root.left);
    int rightSum = sumOddBranches(root.right);
    if(root.right != null || root.left != null){
      if(root.data % 2 != 0) return root.data + leftSum + rightSum;
    }
    return leftSum + rightSum;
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
    Map<Integer, Integer> timesMap = new HashMap<>();
    while(current != null){
      if(!timesMap.containsKey(current.data)){
        timesMap.put(current.data, 1);
      }
      else{
        timesMap.put(current.data, timesMap.get(current.data) + 1);
      }
      current = current.next;
    }
    return timesMap;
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
    int listHigh = Integer.MIN_VALUE;
    int listLow = Integer.MAX_VALUE;
    ListNode current = head;
    while(current != null){
      if(current.data > listHigh) listHigh = current.data;
      if(current.data < listLow) listLow = current.data;
      current = current.next;
    }
    int listDiff = listHigh - listLow;
    int treeHigh = TreeMax(root);
    int treeLow = TreeMin(root);
    int treeDiff = treeHigh - treeLow;
    if(treeDiff > listDiff) return "tree";
    return "list";
  }

  private static int TreeMax(TreeNode root){
    if(root == null) return Integer.MIN_VALUE;
    int leftMax = TreeMax(root.left);
    int rightMax = TreeMax(root.right);
    if(leftMax > rightMax && leftMax > root.data) return leftMax;
    if(rightMax > root.data) return rightMax;
    else return root.data;
  }

  private static int TreeMin(TreeNode root){
    if(root == null) return Integer.MAX_VALUE;
    int leftMin = TreeMin(root.left);
    int rightMin = TreeMin(root.right);
    if(leftMin < rightMin && leftMin < root.data) return leftMin;
    else if (rightMin < root.data) return rightMin;
    else return root.data;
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
    double listCount = 0;
    double listSum = 0;
    ListNode current = head;
    while(current != null){
      listSum += current.data;
      listCount ++;
      current = current.next;
    }
    double ListAVG = listSum / listCount;

    double treeSum = TreeSum(root);
    double treeCount = TreeCount(root);
    System.out.println("treecount = "+ treeCount + " treesum =" + treeSum);
    double treeAVG = treeSum / treeCount;
    System.out.println(treeAVG);
    System.out.println(ListAVG);
    if(treeAVG > ListAVG) return "tree";
    else return "list";
  }

  private static int TreeSum(TreeNode root){
    if(root == null) return 0;
    return TreeSum(root.left) + TreeSum(root.right) + root.data;
  }
  private static int TreeCount(TreeNode root){
    if(root == null) return 0;
    return TreeCount(root.left) + TreeCount(root.right) + 1;
  }
}