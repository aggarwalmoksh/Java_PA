// Last updated: 12/18/2026, 1:12:34 AM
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
17
18    public void inorder(TreeNode root, ArrayList<Integer> list) {
19        if (root == null) return;
20
21        inorder(root.left, list);
22        list.add(root.val);
23        inorder(root.right, list);
24    }
25
26
27    public boolean isValidBST(TreeNode root) {
28        ArrayList<Integer> list = new ArrayList<>();
29
30        inorder(root, list);
31
32        for (int i = 1; i < list.size(); i++) {
33            if (list.get(i) <= list.get(i-1)) {
34                return false;
35            }
36        }
37        return true;
38    }
39}