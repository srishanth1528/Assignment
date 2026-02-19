package assessment;
class fin{
	public static void main(String[] args) {
		int arr[] = {1, 0, 3, 0, 5};

		int index = 0;

		for (int i = 0; i < arr.length; i++) {
		    if (arr[i] != 0) {
		        int temp = arr[i];
		        arr[i] = arr[index];
		        arr[index] = temp;
		        index++;
		    }
		}
		for (int num : arr) {
            System.out.print(num + " ");
        }
	}
}