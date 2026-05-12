public class Solution {
    public static void task01(){
        Integer[] szamList = {40,50,2,5,15,16};
        int n = szamList.length;
        int min = szamList[0];
        for(int i = 0; i  < n; i++){
            if(min > szamList[i]){
                min = szamList[i];
            }
        }
        System.out.println("Minimum kiválasztás tétel: "+min);
    }
}
