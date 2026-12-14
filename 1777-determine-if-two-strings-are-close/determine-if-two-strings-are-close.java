class Solution {
    public boolean closeStrings(String word1, String word2) {
        int n1=word1.length();
        int n2=word2.length();
        if(n1!=n2) return false;
        HashMap<Character,Integer> map=new HashMap<>();
        for(char c:word1.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);

        }
        HashMap<Character,Integer> map1=new HashMap<>();
        for(char c:word2.toCharArray()){
            map1.put(c,map1.getOrDefault(c,0)+1);
        }
        if(!map.keySet().equals(map1.keySet())) return false;

        List<Integer> l1=new ArrayList<>(map.values());
        List<Integer> l2=new ArrayList<>(map1.values());
        Collections.sort(l1);
        Collections.sort(l2);
        return l1.equals(l2);

    }
}