class Solution {
    int [] parent;
    int find (int x){
        while (parent[x]!=x){
            parent[x] = parent[parent[x]];
            x = parent [x];
        }
         return x;
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        parent = new int [n];
        for(int i = 0 ; i < n ; i++){
            parent[i] = i;
        }

        for(List<Integer> p : pairs){
            int a = find(p.get(0));
            int b = find(p.get(1));
            parent [a] = b;
        }
        int[][] count = new int [n][26];
        for(int i = 0 ; i < n ; i++){
            count [find(i)][s.charAt(i) - 'a']++;
        }
        char[]result = new char[n];
        for(int i = 0 ; i < n ; i++){
            int root = find (i);
            for(int c = 0 ; c < 26 ; c++){
                if(count[root][c] > 0 ){
                    result[i] = (char)('a' + c);
                    count[root][c]--;
                    break;
                }
            }
        }
        return new String(result);
    }
}