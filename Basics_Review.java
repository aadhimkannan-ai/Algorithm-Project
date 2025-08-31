import java.util.ArrayList;
public class Basics_Review 
	{
	
	public static void main(String[] args)
    {
        int[] arr = {5, 2, 8, 1};
        printArray(sortDescending(arr));

        int[] nums = {4, 6};
        System.out.println(findLCM(nums));
        System.out.println(findHCF(nums));
        System.out.println(SquareRoot(16));
        System.out.println(countOccurrences("hi", "hihellohi"));
        System.out.println(findNthPrime(5));

        int[][] a = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int[][] b = {
            {9, 8, 7},
            {6, 5, 4},
            {3, 2, 1}
        };
        printMatrix(multiply(a, b));

       
    }

	public static void printArray(int[] arr)
    {
        for (int x : arr)
        {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    public static void printMatrix(int[][] m)
    {
        for (int i = 0; i < 3; i++)
        {
            for (int j = 0; j < 3; j++)
            {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }
    
	
	//#1
	public static int[] sortDescending(int[] arr) 
	{
		//bubble sort
		int n = arr.length;
	    for (int i = 0; i < n - 1; i++)
	    {
	        for (int j = 0; j < n - i - 1; j++)
	        {
	            if (arr[j] < arr[j + 1])
	            {
	                int temp = arr[j];
	                arr[j] = arr[j + 1];
	                arr[j + 1] = temp;
	            }
	        }
	    }
	    return arr;
	}
	
	//#2
	public static int findLCM(int[] arr) 
	{
	    int lcm = arr[0];
	    for (int i = 1; i < arr.length; i++) 
	    {
	        int a = lcm; 
	        int b = arr[i];
	        while (b != 0) 
	        {
	            int t = b;
	            b = a % b;
	            a = t;
	        }
	        lcm = (lcm * arr[i]) / a;
	    }
	    return lcm;
	}
	
	//#3
	public static int findHCF(int[] arr) 
	{
	    int hcf = arr[0];
	    for (int i = 1; i < arr.length; i++) 
	    {
	        int a = hcf; 
	        int b = arr[i];
	        while (b != 0) 
	        {
	            int t = b;
	            b = a % b;
	            a = t;
	        }
	        hcf = a;
	    }
	    return hcf;
	}
	
	//#4
	public static String SquareRoot(int n)
	{
		int i =0;
		if(n<0)
		{
			return "not possible";
		}
		else
		{
			
			while(i*i<=n)
			{
				i++;
			}
		}
		return i-1+" ";
	}
	//#5
	public static int countOccurrences(String strOne, String strTwo) 
	{
	    int count = 0;
	    for (int i = 0; i <= strTwo.length() - strOne.length(); i++) 
	    {
	        if (strTwo.substring(i, i + strOne.length()).equals(strOne)) 
	        {
	            count++;
	        }
	    }
	    return count;
	}
	
	//#6
	public static int findNthPrime(int n)
	{
	    int count = 0;
	    for (int i = 2; i <= 9999; i++)
	    {
	        boolean prime = true;
	        for (int j = 2; j * j <= i; j++)
	        {
	            if (i % j == 0)
	            {
	                prime = false;
	                break;
	            }
	        }
	        if (prime)
	        {
	            count++;
	            if (count == n)
	            {
	                return i;
	            }
	        }
	    }
	    return -1;
	}
	
	//7
	public static int simpleCalcAdd(String a, String b) 
	{
		String digits = "0123456789";
        int num1 = 0;
        int num2 = 0;

        for (int i = 0; i < a.length(); i++)
        {
            char c = a.charAt(i);
            for (int j = 0; j < 10; j++)
            {
                if (c == digits.charAt(j))
                {
                    num1 = num1 * 10 + j;
                    break;
                }
            }
        }

        for (int i = 0; i < b.length(); i++)
        {
            char c = b.charAt(i);
            for (int j = 0; j < 10; j++)
            {
                if (c == digits.charAt(j))
                {
                    num2 = num2 * 10 + j;
                    break;
                }
            }
        }

        int[][] table = new int[1001][1001];

        for (int i = 0; i <= 1000; i++)
        {
            for (int j = 0; j <= 1000; j++)
            {
                table[i][j] = i + j;
            }
        }

        return table[num1][num2];
	}
	
	public static int simpleCalcSubtract(String a, String b) 
	{
	    
	}
	
	public static int simpleCalcMultiply(String a, String b) 
	{
	    
	}
	
	public static int simpleCalcDivide(String a, String b) 
	{
	    
	}
	
	//#8
	public static int[][] multiply(int[][] a, int[][] b)
	{
	    int[][] c = new int[3][3];
	    for (int i = 0; i < 3; i++)
	    {
	        for (int j = 0; j < 3; j++)
	        {
	            for (int k = 0; k < 3; k++)
	            {
	                c[i][j] += a[i][k] * b[k][j];
	            }
	        }
	    }
	    return c;
	}
	//#9
	public static int[][] inverse(int[][] a, int [][] b)
	{
		int[][] c = new int [3][3];
		for(int i=3;i>0;i--)
		{
			for(int j=3;j>0;j--)
			{
				for(int k=3;k>0;k--)
				{
					c[i][j]+=a[i][k]*b[i][k];
				}
			}
		}
		return c;
	}
	
	
	
	}

