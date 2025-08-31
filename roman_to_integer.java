class Solution {
    public int romanToInt(String s) {
        Map<Character, Integer> roman = new HashMap<>();
        roman.put('I', 1);
        roman.put('V', 5);
        roman.put('X', 10);
        roman.put('L', 50);
        roman.put('C', 100);
        roman.put('D', 500);
        roman.put('M', 1000);
        int ans = 0;
        for (int i = 0; i < s.length(); i++) {
            int val = roman.get(s.charAt(i));

            // If next character exists and has a higher value, subtract current
            if (i + 1 < s.length() && val < roman.get(s.charAt(i + 1))) {
                ans -= val;
            } else {
                ans += val;
            }
        }

        return ans;





       /* int ans =0;
       for(int i = 0; i < s.length(); i++) {
    if (i + 1 < s.length()) {
        if (s.charAt(i) == 'I' && s.charAt(i+1) == 'V') {
            ans += 4;
            i++;
            continue;
        } else if (s.charAt(i) == 'I' && s.charAt(i+1) == 'X') {
            ans += 9;
            i++;
            continue;
        } else if (s.charAt(i) == 'X' && s.charAt(i+1) == 'L') {
            ans += 40;
            i++;
            continue;
        } else if (s.charAt(i) == 'X' && s.charAt(i+1) == 'C') {
            ans += 90;
            i++;
            continue;
        } else if (s.charAt(i) == 'C' && s.charAt(i+1) == 'D') {
            ans += 400;
            i++;
            continue;
        } else if (s.charAt(i) == 'C' && s.charAt(i+1) == 'M') {
            ans += 900;
            i++;
            continue;
        }
    }
    
    // Handle normal cases
    if (s.charAt(i) == 'I') ans += 1;
    else if (s.charAt(i) == 'V') ans += 5;
    else if (s.charAt(i) == 'X') ans += 10;
    else if (s.charAt(i) == 'L') ans += 50;
    else if (s.charAt(i) == 'C') ans += 100;
    else if (s.charAt(i) == 'D') ans += 500;
    else if (s.charAt(i) == 'M') ans += 1000;
}
        return ans;*/
    }
}