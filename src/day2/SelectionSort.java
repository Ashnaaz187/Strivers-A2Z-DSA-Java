package day2;

public class SelectionSort {

	public static void main(String[] args) {
		int num[]= {3,5,4,1,7};
		int n=num.length;
for(int i=0;i<n-1;i++) {
	int min=i;
	for(int j=i+1;j<n;j++) {
		if(num[j]<num[i]) {
			min=j;
		}
	}
	int temp=num[i];
	num[i]=num[min];
	num[min]=temp;
}
System.out.println("Sorted Array is : ");
for(int i=0;i<n;i++) {
	System.out.println(num[i]+ " ");
}
	}

}
