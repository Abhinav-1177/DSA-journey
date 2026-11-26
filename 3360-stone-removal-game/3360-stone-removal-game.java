class Solution {
    public boolean canAliceWin(int n) {
        int a=10;
        boolean alice=true;
        while(n>=0){
            n=n-a;
            a--;
            alice=(alice==true)?false:true;
        }
        return alice;
    }
}