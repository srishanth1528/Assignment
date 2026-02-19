package assessment;

class missing {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,7,8,9};

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = arr[i] + 1; j < arr[i + 1]; j++) {
                System.out.println(j);
            }
        }
    }
}