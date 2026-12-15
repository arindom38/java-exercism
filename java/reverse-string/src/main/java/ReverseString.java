class ReverseString {

    // in build library used
//    String reverse(String inputString) {
//        return new StringBuilder(inputString).reverse().toString();
//    }

    //    Basic StringBuilder without build in reverse function
//    String reverse(String inputString) {
//        var strArr = inputString.toCharArray();
//        StringBuilder res  = new StringBuilder();
//        for(int i = strArr.length - 1 ; i >= 0 ; i--){
//            res.append(strArr[i]);
//        }
//        return res.toString();
//    }
    //Two pointer Approach
    String reverse(String inputString) {
        char[] arr = inputString.toCharArray();
        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
            char tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }
        return new String(arr);
    }
}
