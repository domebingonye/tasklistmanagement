package com.activeedgesolution.tasklistmanagement.service;

import org.springframework.stereotype.Service;

import java.util.TreeMap;

@Service
public class LongestSubstring {

    public int longestSubstringWithoutRepeating(String value){
        StringBuilder sb = new StringBuilder();
        TreeMap<Integer, String> map = new TreeMap<>();
        for(int i = 0; i<value.length(); i++){
            if(sb.isEmpty()){
                sb.append(value.charAt(i));
            }
            if(i+1 < value.length()){
                if(sb.indexOf(String.valueOf(value.charAt(i+1))) != -1){
                    map.put(sb.length(), sb.toString());
                    sb.setLength(0);
                }
                else {
                    sb.append(value.charAt(i));
                }
            }
        }
        if(!sb.isEmpty()){
            map.put(sb.length(), sb.toString());
        }

        return map.lastKey();
    }
}
