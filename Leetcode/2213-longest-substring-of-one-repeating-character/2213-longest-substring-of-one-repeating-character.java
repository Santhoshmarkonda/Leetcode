class Solution {

    class Node {
        int left;
        int right;

        int prefix;
        int suffix;
        int max;
    }

    Node[] tree;
    char[] s;

    public int[] longestRepeating(
            String str,
            String queryCharacters,
            int[] queryIndices) {

        s = str.toCharArray();

        int n = s.length;

        tree = new Node[4 * n];

        build(1, 0, n - 1);

        int[] ans = new int[queryIndices.length];

        for (int i = 0; i < queryIndices.length; i++) {

            int index = queryIndices[i];
            char ch = queryCharacters.charAt(i);

            // Update the string
            s[index] = ch;

            // Update segment tree
            update(1, index);

            // Root contains answer for entire string
            ans[i] = tree[1].max;
        }

        return ans;
    }

    private void build(int node, int left, int right) {

        tree[node] = new Node();

        tree[node].left = left;
        tree[node].right = right;

        // Leaf node
        if (left == right) {

            tree[node].prefix = 1;
            tree[node].suffix = 1;
            tree[node].max = 1;

            return;
        }

        int mid = left + (right - left) / 2;

        build(node * 2, left, mid);
        build(node * 2 + 1, mid + 1, right);

        merge(node);
    }

    private void update(int node, int index) {

        int left = tree[node].left;
        int right = tree[node].right;

        // Leaf
        if (left == right) {

            tree[node].prefix = 1;
            tree[node].suffix = 1;
            tree[node].max = 1;

            return;
        }

        int mid = left + (right - left) / 2;

        if (index <= mid) {
            update(node * 2, index);
        } else {
            update(node * 2 + 1, index);
        }

        merge(node);
    }

    private void merge(int node) {

        Node current = tree[node];

        Node left = tree[node * 2];
        Node right = tree[node * 2 + 1];

        int leftLength = left.right - left.left + 1;
        int rightLength = right.right - right.left + 1;

        // Initially, best answer is inside either child
        current.max = Math.max(left.max, right.max);

        // Prefix comes from left child
        current.prefix = left.prefix;

        // Suffix comes from right child
        current.suffix = right.suffix;

        // Can the two parts be joined?
        if (s[left.right] == s[right.left]) {

            // Join suffix of left + prefix of right
            current.max = Math.max(
                    current.max,
                    left.suffix + right.prefix);

            // Entire left segment has same character
            if (left.prefix == leftLength) {
                current.prefix = leftLength + right.prefix;
            }

            // Entire right segment has same character
            if (right.suffix == rightLength) {
                current.suffix = rightLength + left.suffix;
            }
        }
    }
}