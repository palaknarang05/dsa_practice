import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

public class postorderiterative2stack {


    class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode right, TreeNode left) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
        public List<Integer> postiteravtive(TreeNode root) {
            TreeNode curr = root;
            TreeNode temp;
            Stack<TreeNode> st = new Stack<TreeNode>();
            List<Integer> list = new LinkedList<>();
            if (root == null) return list;

            while (!st.isEmpty() || curr != null) {
                if (curr != null) {
                    st.push(curr);
                    curr = curr.left;
                }
                else {
                    temp = st.peek().right;
                    if (temp == null) {
                        temp = st.pop();
                        list.add(temp.val);
                        while (!st.isEmpty() && temp == st.peek().right) {
                            temp = st.pop();

                            list.add(temp.val);


                        }
                    } else
                        curr = temp;


                }

            }
        return list;
    }

    public static void main(String[] args) {
        postorderiterative2stack obj = new postorderiterative2stack();

        TreeNode root = obj.new TreeNode(1);
        root.left = obj.new TreeNode(2);
        root.right = obj.new TreeNode(3);
        root.left.left = obj.new TreeNode(4);
        root.left.right = obj.new TreeNode(5);

        System.out.println(obj.postiteravtive(root));
    }
}

