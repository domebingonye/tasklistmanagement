package com.activeedgesolution.tasklistmanagement;

import com.activeedgesolution.tasklistmanagement.service.LongestSubstring;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.util.ObjectUtils;

@SpringBootTest
@RunWith(SpringJUnit4ClassRunner.class)
public class LongestSubNonRepeatingTest {
    @Autowired
    private LongestSubstring longestSubstring;

    @Test
    public void LongestSubNonRepeating(){
        String value = "pwwkew";
        Integer res = longestSubstring.longestSubstringWithoutRepeating(value);
        Assert.assertFalse(ObjectUtils.isEmpty(res));
    }
}
