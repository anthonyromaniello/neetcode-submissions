class Solution {

    public String encode(List<String> strs) {
        if (strs == null) return "";
        else if (strs.isEmpty()) return "emptyList";
        String encoded_String = "";
        for (String str : strs) {
            encoded_String += str.length()+"#"+str;
        }
        return encoded_String;
    }

    public List<String> decode(String str) {
        List<String> decoded_strs = new ArrayList<>();
        if (str.equals("")) {
            decoded_strs.add("");
            return decoded_strs;
        } else if (str.equals("emptyList")) return decoded_strs;
        char[] str_chars = str.toCharArray();
        String str_length = "";
        for (int i = 0; i < str_chars.length; i++) {
            if (str_chars[i] == '#') {
                int endChar = i + 1 + Integer.parseInt(str_length);
                decoded_strs.add(str.substring(i+1,endChar));
                i = endChar - 1; 
                str_length = "";
            } else  str_length += str_chars[i];
        }
        return decoded_strs;
    }
}
