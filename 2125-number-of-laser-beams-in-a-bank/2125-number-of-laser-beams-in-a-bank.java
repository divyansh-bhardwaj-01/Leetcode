class Solution {
    public int numberOfBeams(String[] bank) {
         ArrayList<Integer>ans=new ArrayList<>();
        for(int i=0;i<bank.length;i++){
            int count=0;
            for(int j=0;j<bank[i].length();j++){
              if(bank[i].charAt(j)=='1')count++;
            }
            if(count!=0)
            ans.add(count);
        }
        int res=0;
        for(int i=1;i<ans.size();i++){
            int temp=ans.get(i)*ans.get(i-1);
            res=res+temp;
        }
        return res;
    }
}