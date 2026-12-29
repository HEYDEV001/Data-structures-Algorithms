package Trees.questions.ViewsQuestions;

public class VerticalOrderTraversalOfBinaryTree {
//    public List<List<Integer>> verticalTraversal(TreeNode root) {
//        List<List<Integer>> res = new ArrayList<>();
//        if(root == null){
//            return res;
//        }
//        TreeMap<Integer, TreeMap<Integer, ArrayList<Integer>>> map = new TreeMap<>();
//        dfs(root,map,0,0);
//        for(Map.Entry<Integer, TreeMap<Integer, ArrayList<Integer>>> entry : map.entrySet()){
//            // the "map" contains column wise maps which contains level wise list
//            // map -> comumn wise maps -> level wise lists
//            // here we got the level map (levelMap contains level wise list)
//            TreeMap<Integer, ArrayList<Integer>> levelMap = entry.getValue();
//            //This would be the level wise list
//            ArrayList<Integer> list = new ArrayList<>();
//            // Level wise Sorting
//            for(Map.Entry<Integer, ArrayList<Integer>> listEntry: levelMap.entrySet()){
//                // here we are getiing the list columnwise then we're sorting its element and adding to the "list"
//                // Each level map contains columnwise lists
//                ArrayList<Integer> subList = listEntry.getValue();
//                Collections.sort(subList);
//                list.addAll(subList);
//            }
//            // here we are adding the list (with sorted elements ) to the result
//            res.add(list);
//        }
//        return res;
//
//    }
//    private void dfs(TreeNode root, TreeMap<Integer, TreeMap<Integer, ArrayList<Integer>>> map , int level, int col){
//        if(root == null){
//            return;
//        }
//        // Insert in map
//        // col
//        if(!map.containsKey(col)){
//            map.put(col,new TreeMap<>());
//        }
//
//        // level
//        if(!map.get(col).containsKey(level)){
//            map.get(col).put(level, new ArrayList<>());
//        }
//        // value;
//        map.get(col).get(level).add(root.val);
//        // move left
//        dfs(root.left, map,level+1,  col-1 );
//        //move right
//        dfs(root.right, map,level+1, col+1);
//    }
}
