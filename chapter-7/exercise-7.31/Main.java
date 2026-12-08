import java.util.Scanner;

public class Main
{

	public static void main(String[] args) {

		// scanner input
		Scanner input = new Scanner (System.in);

        // entry for size of 1st list
		System.out.println("Enter the number of values for list 1: ");


		// creates the size of list 1
		int size1 = input.nextInt();

		// 1st array, using int from list1 variable for size
		int[] list1 = new int[size1];

        System.out.println("Enter list 1:");
		// loop for list 1 to read all numbers entered

		int i;
		for (i = 0 ; i < list1.length; i++) {
			list1[i] = input.nextInt();
		}

        // entry for size of 2nd list
        System.out.println("Enter the number of values for list 2: ");


		// creates the size of list 2
		int size2 = input.nextInt();

		// 1st array, using int from list2 variable for size
		int[] list2 = new int[size2];

        System.out.println("Enter list 2:");
		// loop for list 2 to read all numbers entered

		int j;
		for (j = 0 ; j < list2.length; j++) {
			list2[j] = input.nextInt();
		}

		// Calls merge method and uses list1 and list2 varibles as parameters
		int[] mergedList = merge(list1, list2);

		System.out.print(" The merged list is ");

		for (int i1 = 0; i1 < mergedList.length; i1++) {
			System.out.print(mergedList[i1] + " ");
		}
	}
	// method that merges both lists and returns an array when called
	public static int[] merge(int[] list1, int[] list2) {

		// array that will store both list
		int[] merged = new int[list1.length +list2.length];

		int i = 0;
		int j = 0;
		int k = 0;

		// while loops that verifies that i and j are both less than length of lists
		while (i < list1.length && j < list2.length) {

			// checks if value of position at list 1 is less than position at j
			if (list1[i] <= list2[j]) {

				// add i to next position in merged array if it is a smaller value tha j
				merged[k] = list1[i];
				// goes to next postion in array
				i++;
			}

			else {
				// add j to next position in merged array if it is smaller than i
				merged[k] = list2[j];
				// goes to next position in array
				j++;
			}

			// goes to next position in merged array
			k++;
		}

		// copies any remaining elements from list1

		while (i < list1.length) {

			merged[k] = list1[i];
			i++;
			k++;
		}

		// copies any remaining elements from list2

		while (j < list2.length) {

			merged[k] = list2[j];
			j++;
			k++;
		}

		return merged;



	}
}

