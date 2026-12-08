import java.util.ArrayList;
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
    ListNode curr = head;
    int index = 0;
    int sum = 0;

    while (curr != null){
      if (index % 2 != 0){
        sum += curr.data;
      }
      curr = curr.next;
      index++;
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
    ListNode curr = head;
    int length = 0;
    while (curr != null){
      curr = curr.next;
      length++;
    }

    curr = head;
    for (int i = 0; i < length - 3; i++) {
      curr = curr.next;
    }
    int max = curr.data;

    while (curr != null){
      if (max < curr.data){
        max = curr.data;
      }
      curr = curr.next;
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
      if (root == null){
        return 0;
      }
      int sum = 0;
      if(root.left == null && root.right == null){
        if(root.data % 2 == 0){
          sum += root.data;
        }
        return sum;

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
      if (root == null){
        return 0;
      }
      int sum = 0;
      if(root.left != null || root.right != null){
        if(root.data % 2 != 0){
          sum += root.data;
        }
      }
      return sum + sumOddBranches(root.left) + sumOddBranches(root.right);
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
    ListNode curr = head;

    while (curr != null){
      if (count.containsKey(curr.data)){
        count.put(curr.data, count.get(curr.data) + 1);
      }else{
      count.put(curr.data, 1);
      }
      curr = curr.next;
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

  /*I had a big struggle with the tree part and was very confuesed on how to collect the highest and lowest
  but after looking at my notes i thought i could use an arraylist to store the values and then in the main method just call it there and compare. */
    private static void collect (TreeNode root, ArrayList<Integer> values){
    if (root == null){
      return;
    }
    values.add(root.data);
    collect(root.left, values);
    collect(root.right, values);

  }
  
  public static String higherRange(ListNode head, TreeNode root) {
    ListNode curr = head;
    int lLowest = curr.data;
    int lHighest = curr.data;

    curr = curr.next;
    while (curr != null){
      if (curr.data > lHighest){
        lHighest = curr.data;
      }if (curr.data < lLowest){
        lLowest = curr.data;
      }
      curr = curr.next;
    }
    int lRange = lHighest - lLowest;

    ArrayList<Integer> values = new ArrayList<>();
    collect(root, values);
    int TMin = values.get(0);
    int TMax = values.get(0);

    for (int value : values){
      if(value > TMax){
        TMax = value;
      }if(value < TMin){
        TMin = value;
      }
    }
    int tRange = TMax - TMin;
    if (lRange > tRange){
      return "list";
    }
    return "tree";
    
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


  /*  for this problem i struggled a bit with trying to find the average for the tree and ended up using helper methods 
      to help me solve it. i ended up making every int a double so i wouldnt need to convert them last minute and it turned out fine. i think i'll
      review some more on the trees and how to do stuff like this.
  */
  private static int Treesum(TreeNode root){
  if(root == null){
    return 0;
  }
  return root.data + Treesum(root.left) + Treesum(root.right);
}
private static double Treecount(TreeNode root){
  if(root == null){
    return 0.0;

  }
  return 1 + Treecount(root.left) + Treecount(root.right);
}
  public static String higherAverage(ListNode head, TreeNode root) {
    ListNode curr = head;
    double sum = 0;
    double length = 0;
    while (curr != null) {
      sum += curr.data;
      curr = curr.next;
      length++;
    }


    double listAve = sum / length;
    double treeAve = Treesum(root)/Treecount(root);

    if (treeAve < listAve){
      return "list";
    }
    return "tree";

}
}

