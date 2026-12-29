class Solution {
    public void duplicateZeros(int[] arr) {
        int[] result = new int[arr.length];
        int j = 0;

        for(int i = 0; i < arr.length && j < arr.length; i++){
            if(arr[i] == 0){
                result[j++] = 0;

                if(j < arr.length){
                    result[j++] = 0;
                }
            } else{
                result[j++] = arr[i];
            }
        }   

        for(int i = 0; i < arr.length; i++){
                arr[i] = result[i];
        }
    }
}