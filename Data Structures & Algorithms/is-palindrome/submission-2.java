class Solution {
    public boolean isPalindrome(String s) {
        String sp = s.replaceAll("\\p{Punct}", "");
        sp = sp.replace(" ", "");
        sp = sp.toLowerCase();

        System.out.println(sp);

        for (int i = 0; i < sp.length(); i++) {
            if (i == sp.length() - 1 - i) {
                break;
            }

            if (sp.charAt(i) != sp.charAt(sp.length() - 1 - i)) {
                return false;
            }
        }

        return true;
    }
}
