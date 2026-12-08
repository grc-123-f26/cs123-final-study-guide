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
    if (head == null) {
      return 0;
    }
    int sum = 0;
    ListNode current = head;
    int index = 0;
    while (current != null) {
      if (index % 2 != 0) {
        sum += current.data;
      }
      current = current.next;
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
    int max = Integer.MIN_VALUE;
    ListNode current = head;
    while (current != null) {
      if (current.next == null || current.next.next == null || current.next.next.next == null) {
        if (current.data > max) {
          max = current.data;
        }
      }
      current = current.next;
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
    if (root == null) {
      return sum;
    }
    if (root.left == null && root.right == null && root.data % 2 == 0) {
      sum += root.data;
    }
     sum += sumEvenLeaves(root.left);
     sum += sumEvenLeaves(root.right);   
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
    if (root == null) {
      return sum;
    }
    if (root.left != null && root.data % 2 != 0 || root.right != null && root.data % 2 != 0 ) {  
      sum += root.data;
    }
    sum += sumOddBranches(root.left);
    sum += sumOddBranches(root.right);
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
    Map<Integer, Integer> count = new HashMap<>();
    ListNode current = head;
    while (current != null) {
      if (count.containsKey(current.data)) {
        count.put(current.data, count.get(current.data) + 1);
      } else {
        count.put(current.data, 1);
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

    int listMin = head.data;
    int listMax = head.data;

    // Find min and max in linked list
    ListNode current = head;

    while (current != null) {
        if (current.data < listMin) {
            listMin = current.data;
        }

        if (current.data > listMax) {
            listMax = current.data;
        }

        current = current.next;
    }

    int listRange = listMax - listMin;

    // Find min and max in tree
    int treeMin = findMin(root);
    int treeMax = findMax(root);

    int treeRange = treeMax - treeMin;

    if (listRange > treeRange) {
        return "list";
    } else {
        return "tree";
    }
}

public static int findMin(TreeNode root) {
    if (root == null) {
        return Integer.MAX_VALUE;
    }

    int min = root.data;

    min = Math.min(min, findMin(root.left));
    min = Math.min(min, findMin(root.right));

    return min;
}

public static int findMax(TreeNode root) {
    if (root == null) {
        return Integer.MIN_VALUE;
    }

    int max = root.data;

    max = Math.max(max, findMax(root.left));
    max = Math.max(max, findMax(root.right));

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
    if (head == null || root == null) {
            return null;
        }
        double listAverage = getAverage(head);
        double treeAverage = average(root);
        if (listAverage > treeAverage) {
            return "list";
        } else {    
            return "tree";
        }
    }
    private static double getAverage(ListNode head) {       
        if (head == null) {
            return 0;
        }
        int sum = 0; 
        int count = 0;
        ListNode current = head;
        while (current != null) {
            sum += current.data;
            count++;
            current = current.next;
        }
        return (double) sum / count;
    }        
  public static int sum(TreeNode root) {
        if (root == null) return 0;
        return root.data + sum(root.left) + sum(root.right);
    }

  
    public static int count(TreeNode root) {
        if (root == null) return 0;
        return 1 + count(root.left) + count(root.right);
    }


    public static double average(TreeNode root) {
        int totalNodes = count(root);
        if (totalNodes == 0) return 0.0;
        return (double) sum(root) / totalNodes;
    } 
  }
