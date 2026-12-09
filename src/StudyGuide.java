import java.util.Map;
import java.util.HashMap;
/**
 * Each method below corresponds to one problem on the study guide.
 * Replace the body of each method with your solution. Attempt each
 * problem on paper first!
 */
public class StudyGuide {

    public static int sumOddIndexes(ListNode head) {
        ListNode current = head;
        int index = 0;
        int sum = 0;

        while (current != null) {
            if (index % 2 != 0) {
                sum += current.data;
            }

            index++;
            current = current.next;
        }

        return sum;
    }

    public static int maxOfLastThree(ListNode head) {
        ListNode current = head;

        // Stop when current is the first of the last 3 nodes.
        while (current.next.next.next != null) {
            current = current.next;
        }

        int largest = current.data;

        if (current.next.data > largest) {
            largest = current.next.data;
        }

        if (current.next.next.data > largest) {
            largest = current.next.next.data;
        }

        return largest;
    }

    public static int sumEvenLeaves(TreeNode root) {
        if (root == null) {
            return 0;
        }

        if (root.left == null && root.right == null) {
            if (root.data % 2 == 0) {
                return root.data;
            }

            return 0;
        }

        return sumEvenLeaves(root.left)
             + sumEvenLeaves(root.right);
    }

    public static int sumOddBranches(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int sum = 0;

        if (root.left != null || root.right != null) {
            if (root.data % 2 != 0) {
                sum += root.data;
            }
        }

        return sum
             + sumOddBranches(root.left)
             + sumOddBranches(root.right);
    }

    public static Map<Integer, Integer> countOccurrences(ListNode head) {
        Map<Integer, Integer> nums = new HashMap<>();
        ListNode current = head;

        while (current != null) {
            int value = current.data;

            if (nums.containsKey(value)) {
                nums.put(value, nums.get(value) + 1);
            } else {
                nums.put(value, 1);
            }

            current = current.next;
        }

        return nums;
    }

    public static String higherRange(ListNode head, TreeNode root) {
        ListNode current = head;
        int listMin = head.data;
        int listMax = head.data;

        while (current != null) {
            if (current.data < listMin) {
                listMin = current.data;
            }

            if (current.data > listMax) {
                listMax = current.data;
            }

            current = current.next;
        }

        // Index 0 stores the minimum; index 1 stores the maximum.
        int[] minMax = {root.data, root.data};
        helperRange(root, minMax);

        int listRange = listMax - listMin;
        int treeRange = minMax[1] - minMax[0];

        if (listRange > treeRange) {
            return "list";
        }

        return "tree";
    }

    private static void helperRange(TreeNode root, int[] minMax) {
        if (root == null) {
            return;
        }

        if (root.data < minMax[0]) {
            minMax[0] = root.data;
        }

        if (root.data > minMax[1]) {
            minMax[1] = root.data;
        }

        helperRange(root.left, minMax);
        helperRange(root.right, minMax);
    }

    public static String higherAverage(ListNode head, TreeNode root) {
        ListNode current = head;
        int listSum = 0;
        int listCount = 0;

        while (current != null) {
            listSum += current.data;
            listCount++;

            current = current.next;
        }

        // Index 0 stores the sum; index 1 stores the node count.
        int[] sumCount = new int[2];
        helperDfs(root, sumCount);

        double listAverage = (double) listSum / listCount;
        double treeAverage = (double) sumCount[0] / sumCount[1];

        if (listAverage > treeAverage) {
            return "list";
        }

        return "tree";
    }

    private static void helperDfs(TreeNode root, int[] sumCount) {
        if (root == null) {
            return;
        }

        sumCount[0] += root.data;
        sumCount[1]++;

        helperDfs(root.left, sumCount);
        helperDfs(root.right, sumCount);
    }
}