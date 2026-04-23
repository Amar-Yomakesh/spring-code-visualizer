package com.amar.spring.service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;

public class ServiceImpl {
    public int returnIndex(int[] in_list, int target){
        int left = 0,right = in_list.length -1;

        while (left<=right){
            int mid = (left+right)/2;
            if (in_list[mid] ==target){
                return mid;
            }
            if (in_list[mid] > target){
                right = mid - 1; // adjust right
            }
            if (in_list[mid] < target){
                left = mid + 1;
            }
        }
        return left;
    }

    public boolean validateSudoku(List<List<Character>> sudoku){
        HashSet<String> seen = new HashSet<>();
        for (int i = 0; i < 9; i++){
            for (int j = 0; j < 9; j++){
                char num = sudoku.get(i).get(j);
                if (num != '.') {
                    if (!seen.add("row" + i +"value" + num) ||
                            !seen.add("column" + j +"value" +num) || !seen.add("box" + i/3 + - + j/3 +"value" + num)) {
                        return false;
                    }}}
        }
        return true;
    }


    public void CurrentDateTimeExample() {
        LocalDateTime currentDateTime = LocalDateTime.now();
        LocalDateTime thresholdDateTime = LocalDateTime.parse("2026-03-17T16:00:17.776228");
        System.out.println("Current Date and Time: " + currentDateTime);
        // Example Output: 2026-03-16T15:00:00.014083
    }

    public void stringExample(){
        String a = "java";
        String b = new String("java");
        String c = "java";
        System.out.println(a == b);
        System.out.println(a == c);
        System.out.println(a.equals(b));
        System.out.println(a.equals(c));
    }

}
