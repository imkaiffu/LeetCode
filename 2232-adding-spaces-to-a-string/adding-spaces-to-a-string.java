class Solution {
    public String addSpaces(String s, int[] spaces) {
        StringBuilder sb = new StringBuilder(s.length() + spaces.length);
        int spaceIdx = 0;
        int n = spaces.length;

        for (int i = 0; i < s.length(); i++) {
            if (spaceIdx < n && i == spaces[spaceIdx]) {
                sb.append(' ');
                spaceIdx++;
            }
            sb.append(s.charAt(i));
        }

        return sb.toString();
    }
}