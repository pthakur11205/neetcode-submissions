class Solution {

    public void main(String[] args) {
        List<String> strs = List.of("Hello", "I'm", "Paul");
        String res = encode(strs);
        System.out.println(res);
        List<String> result = decode(res);
        for(String str: result) {
            System.out.print(str + " ");
        }
    }

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String str: strs) {
            sb.append(str.length()).append("#").append(str);
        }
        return sb.toString();
    }

    //5#Hello5#World
    // i=7
    // j=7
    public List<String> decode(String str) {
        int i=0;
        int j=0;
        List<String> res = new ArrayList<>();
        while(i < str.length()) {
            while(str.charAt(j) != '#') {
                j++;
            }
            int length = Integer.parseInt(str.substring(i, j));
            i=j+1;
            j = i+length;
            res.add(str.substring(i, j));
            i=j;
        }
        return res;
    }
}
