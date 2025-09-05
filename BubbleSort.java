 public class BubbleSort
 {
    public static void main(String[] args)
    {
        String arr[] = { "pallab ", "sayan", "souvik", "rupsha", "arka" };
        int i;
        int n = 5;
        System.out.println("Given array is:- ");
        for (int k = 0; k < n; k++)
        {
            System.out.println(arr[k]);
        }
        for (i = 0; i < n - 1; i++)
        {
            for (int j = 0; j < n - 1 - i; j++)
            {
                if (arr[j].compareTo(arr[j + 1]) > 0)
                {
                    String temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.println("\nSorted array is :- ");
        for (int k = 0; k < n; k++)
        {
            System.out.println(arr[k]);
        }
    }
}

