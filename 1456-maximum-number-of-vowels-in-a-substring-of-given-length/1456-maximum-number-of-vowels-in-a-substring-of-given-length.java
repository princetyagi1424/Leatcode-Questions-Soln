class Solution {
    public int maxVowels(String s, int k) {
        int count=0;
        for(int i=0;i<k;i++){
            char ch=s.charAt(i);
            if(ch=='a' ||ch=='u'||ch=='o'||ch=='i'||ch=='e'){
                count++;
            }
        }
        int max=count;
        for(int i=k;i<s.length();i++){
            char remove=s.charAt(i-k);
            char add=s.charAt(i);
            if(remove=='a' ||remove=='u'||remove=='o'||remove=='i'||remove=='e'){
                count--;
            }
            if(add=='a' ||add=='u'||add=='o'||add=='i'||add=='e'){
                count++;
            }
            max=Math.max(max,count);
        }
        return max;
    }
}