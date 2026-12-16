class Solution {
    // 5#hello5#world
    public String encode(List<String> strs) {
        StringBuilder encode = new StringBuilder();
        for(String str: strs){
            encode.append( str.length() + "#"+str);
        }
        return encode.toString();
    }

    public List<String> decode(String str) {
        List<String > decode = new ArrayList<>();
        int sp = 0;
        int ep = str.length();
        while(sp<ep){
            int delimeter = str.indexOf("#" , sp);
            int len = Integer.parseInt(str.substring(sp , delimeter));
            decode.add(str.substring(delimeter+1 , delimeter+len+1));
            sp = delimeter + 1 + len;
        }
        return decode;
    }
}
