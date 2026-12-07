class Solution {
    public int finalValueAfterOperations(String[] operations) {
        int val = 0;
        int i;
        for (i=0; i<operations.length; i++){
            if (operations[i].equals("X++") || operations[i].equals("++X") ){
                val++;
            } else {val--;}
        }
        return val;
    }
}