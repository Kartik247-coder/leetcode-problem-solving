
class Solution {
    public static class Pair{
        int depth;
        int par;
        Pair(int depth,int par){
            this.depth=depth;
            this.par=par;
        }
    }

    public static List<Pair> list;

    public static void help(TreeNode root,int target,int level,int parent){
        if(root==null) return;

        if(root.val==target){
            list.add(new Pair(level,parent));
            return;
        }

        help(root.left,target,level+1,root.val);
        help(root.right,target,level+1,root.val);
    }

    public boolean isCousins(TreeNode root, int x, int y) {
        list=new ArrayList<>();

        help(root,x,0,-1);
        help(root,y,0,-1);

        if(list.size()<2) return false;

        if(list.get(0).depth==list.get(1).depth &&
           list.get(0).par!=list.get(1).par)
            return true;
        else
            return false;
    }
}
