import java.util.*;     //include the all util package
class CollectionFremeworkArrays
{
    public static void main(String[] args)
    {
        int arr[]={10,40,50,15,60};
        Arrays.sort(arr);
        /*System.out.println("sorted array is:- ");   //using foreach loop
        for(int i : arr)
        {
            System.out.print(" "+i);
        }*/
        System.out.println("sorted array is:- ");
        for(int i=0; i<arr.length; i++ )
        {
            System.out.print(" "+arr[i]);
        }
        int searchKey=15;

        System.out.println("\nIndex position is:- \n"+Arrays.binarySearch(arr,2,3,searchKey));   // pos ar taka ak basi hoba mana=[-pos-1]
        int arr1[]={10,15,40,50,60};
        System.out.println("Compare Array: "+Arrays.compare(arr, arr1));
        System.out.println("Compare Array: "+Arrays.equals(arr, arr1));
        Arrays.fill(arr1, searchKey);
        System.out.println("Fillup the Array by the searchkey: "+Arrays.toString(arr1));
    }
}