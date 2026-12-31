class Solution {
    public boolean validMountainArray(int[] arr) {

        int i = 0;
        int j = arr.length - 1;

        if(arr.length < 3) {
            return false;
        }

        while(i < arr.length - 1 && arr[i] < arr[i + 1]) {
            i++;
        }

        while(j > 0 && arr[j] < arr[j - 1]) {
            j--;
        }

        return i == j && i != 0 && j != arr.length - 1;
    }
}