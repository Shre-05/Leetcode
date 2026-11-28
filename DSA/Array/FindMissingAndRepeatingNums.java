public class FindMissingAndRepeatingNums {
    public static void main(String[] args) {
      FindMissingAndRepeatingNumsSolution f=new FindMissingAndRepeatingNumsSolution();
      int[]arr={4,3,6,2,1,1};
      System.out.println("\nCoutning approach: ");
      f.countingApproach(arr, arr.length);
      System.out.println("\nhashing approach: ");
      f.hashingApproach(arr, arr.length);
      System.out.println("\nmath approach: ");
      f.mathApproach(arr, arr.length);
    }
}
class FindMissingAndRepeatingNumsSolution{
    public void countingApproach(int[]arr,int n){
        for(int i=1;i<=n;i++){
            int cnt=0;
            int num=i;
            for(int j=0;j<n;j++){
                if(arr[j]==num){
                    cnt++;
                }
            }
            if(cnt==2){
                System.out.println("Repaeting num: "+num);
            }
            else if(cnt==0){
                System.out.println("missing num: "+num);
            }
        }
    }

    public void hashingApproach(int[]arr,int n){
        int[]hash=new int[n+1];

        for(int i=0;i<n;i++){
            hash[arr[i]]++;
        }

        for(int i=1;i<=n;i++){
            if(hash[i]==2){
                System.out.println("Repeating num: "+i);
            }
            else if(hash[i]==0){
                System.out.println("Missing num: "+i);
            }
        }
    }
    public void mathApproach(int[]arr,int n){
        int sn=n*(n+1)/2;
        int sn2=(n*(n+1)*(2*n+1))/6;
        int s=0;
        int s2=0;


        for(int i=0;i<n;i++){
            s+=arr[i];
            s2+=arr[i]*arr[i];
        }

        int val1=s-sn;
        int val2=s2-sn2;

        val2=val2/val1;

        int x=(val1+val2)/2;
        int y=(x-val1);
        System.out.println("Missing num: "+y);
        System.out.println("Repeating num: "+x);




    }
}
