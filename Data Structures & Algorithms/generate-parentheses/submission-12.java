class Solution {
    List<String> res = new ArrayList<>();
    StringBuilder stack = new StringBuilder();
    public List<String> generateParenthesis(int n) {
        backtrack(n, 0, 0);
        return res;
    }

    private void backtrack(int n, int close, int open) {
        if(close == n && open == n) {
            res.add(stack.toString());
            return;
        }

        if(open < n) {
            stack.append("(");
            backtrack(n, close, open+1);
            stack.deleteCharAt(stack.length()-1);
        }

        if(close < open) {
            stack.append(")");
            backtrack(n, close+1, open);
            stack.deleteCharAt(stack.length()-1);
        }
    }
}
