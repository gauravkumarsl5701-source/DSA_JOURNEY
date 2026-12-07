class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        List<String> ans = new ArrayList<>();
        for(String word : words) {
            HashMap<Character, Character> map = new HashMap<>();
            HashSet<Character> set = new HashSet<>();
            boolean valid=true;
            for(int i=0;i<pattern.length();i++) {
                char ch=pattern.charAt(i);
                char c=word.charAt(i);
                if(map.containsKey(ch)) {
                    if(map.get(ch) != c) {
                        valid=false;
                        break;
                    }
                }
                else {
                    if(set.contains(c)) {
                        valid = false;
                        break;
                    }
                    map.put(ch,c);
                    set.add(c);
                }
            }
            if(valid) {
                ans.add(word);
            }
        }
        return ans;
    }
}