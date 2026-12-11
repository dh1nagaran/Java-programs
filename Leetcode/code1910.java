class Solution {
    public String removeOccurrences(String s, String part) {
        while (s.contains(part)) {
            s = RemovePart(s, part);
        }
        return s;
    }

    String RemovePart(String s, String part) {
        int index = s.indexOf(part);
        return s.substring(0, index) + s.substring(index + part.length());
    }
}
