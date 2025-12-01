package org.example;

import java.util.ArrayList;
import java.util.List;

public class SubsetsEqualsTarget {

    public static void findSubsetsEqualToTarget(int[] arr, int index, int target, List<List<Integer>>output, List<Integer>temp){
        if(index<0){
            if(target==0){
                output.add(new ArrayList<>(temp));
            }
            return;
        }

        findSubsetsEqualToTarget(arr,index-1,target,output,temp);
            temp.add(arr[index]);
            findSubsetsEqualToTarget(arr,index-1,target-arr[index],output,temp);
            temp.remove(temp.size()-1);

    }

    public static List<List<Integer>>getSubsets(int[] nums,int target){
        List<List<Integer>>result = new ArrayList<>();
        findSubsetsEqualToTarget(nums,nums.length-1,target,result,new ArrayList<>());
      return result;
    }

    public static void main(String[] args) {
        int[] nums = {2,3,5};
        int target = 8;
        System.out.println(getSubsets(nums,target));
    }
}
