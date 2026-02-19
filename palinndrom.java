package assessment;


class palindrome{
	public static void main(String[] args) {
		int arr[] = {1, 2, 3, 2, 1};
		int rev[] = new int[arr.length];

		for (int i = 0; i < arr.length; i++) {
		    rev[i] = arr[arr.length - 1 - i];
		}

		boolean isPalindrome = true;
		for (int i = 0; i < arr.length; i++) {
		    if (arr[i] != rev[i]) {
		        isPalindrome = false;
		        break;
		    }
		}

		System.out.println(isPalindrome ? "Palindrome" : "Not Palindrome");

	}
}