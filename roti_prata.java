//Roti prata problem-spoj
import java.util.*;
public class roti_prata {
    static boolean isValidAns(int ranks[], int n, long maxtime){
        int totalp=0;
        for(int i=0; i<ranks.length; i++){
            int time=0;
            int cookspeed= ranks[i];
            int x=1;
            while(time+(cookspeed*x)<=maxtime){
                time+=cookspeed*x;
                totalp++;
                x++;
            }
        }
        if(totalp>=n){
            return true;
        }
        else{
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        System.out.println("Enter array size");
        int I= sc.nextInt();
        int max=0;
        int ranks[]= new int[I];
        for(int i=0; i<I; i++){
            ranks[i]= sc.nextInt();
            max= Math.max(ranks[i], max);
        }
        long ans=0;
        long start=0;
        long end= max*(n*(n+1)/2);
        while(start<=end){
            long mid= start+(end-start)/2;
            if(isValidAns(ranks, n, mid)){
                ans=mid;
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        System.out.println(ans);
    }
}
