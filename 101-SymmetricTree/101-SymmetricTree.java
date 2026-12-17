// Last updated: 12/18/2026, 12:57:53 AM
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
17    public boolean isSymmetric(TreeNode root) {
18        if (root == null) return false;
19
20        return isMirror(root.left, root.right);
21    }
22
23    public boolean isMirror(TreeNode a, TreeNode b) {
24        if (a == null && b == null) return true;
25        if (a == null || b == null) return false;
26
27        if (a.val != b.val) return false;
28
29        return isMirror(a.left, b.right) && isMirror(a.right, b.left);
30    }
31}