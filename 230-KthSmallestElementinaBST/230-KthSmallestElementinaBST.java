// Last updated: 12/18/2026, 1:06:51 AM
1/**
2 * Definition for a binary tree node.
3 * public class TreeNode {
4 *     int val;
5 *     TreeNode left;
6 *     TreeNode right;
7 *     TreeNode() {}
8 *     TreeNode(int val) { this.val = val; }
9 *     TreeNode(int val, TreeNode left, TreeNode right) {
10 *         this.val = val;
11 *         this.left = left;
12 *         this.right = right;
13 *     }
14 * }
15 */
16class Solution {
17    public void inorder(TreeNode root, ArrayList<Integer> list) {
18        if (root == null) return;
19
20        inorder(root.left, list);
21        list.add(root.val);
22        inorder(root.right, list);
23    }
24
25    public int kthSmallest(TreeNode root, int k) {
26        ArrayList<Integer> list = new ArrayList<>();
27        inorder(root, list);
28        return list.get(k-1);
29    }
30}