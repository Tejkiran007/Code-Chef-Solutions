import java.util.Scanner;

public class Take_discount_or_Not {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int x = scanner.nextInt();
            int y = scanner.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }
            int orginal_cost=0;
            for(int i=0;i<n;i++)
            {
                orginal_cost=orginal_cost+a[i];
            }
           int coupon_cost=0;
            for (int i = 0; i<n; i++) {
                if(a[i]<y)
                {
                    coupon_cost +=0;
                }
                else{
                    coupon_cost +=(a[i]-y);
                }
            }
            if((coupon_cost+x)<orginal_cost)
            {
                System.out.println("COUPON");
            }
            else{
                System.out.println("NO COUPON");
            }
        }
    }
}
