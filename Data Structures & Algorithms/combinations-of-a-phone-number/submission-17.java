class Solution {
    String[] digitToChar = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
    List<String> res = new ArrayList<>();
    public List<String> letterCombinations(String digits) {
        if(digits.isEmpty()) return res;
        dfs(0, "", digits);
        return res;
    }

    private void dfs(int i, String s, String digits) {
        if(i >= digits.length()) {
            res.add(s);
            return;
        }

        String chars = digitToChar[digits.charAt(i)-'0'];
        for(char c: chars.toCharArray()) {
            dfs(i+1, s+c, digits);
        }
    }
}
