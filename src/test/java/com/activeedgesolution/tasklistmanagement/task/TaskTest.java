package com.activeedgesolution.tasklistmanagement.task;

import com.activeedgesolution.tasklistmanagement.dto.Task;
import com.activeedgesolution.tasklistmanagement.service.TaskDaoService;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.util.ObjectUtils;

@SpringBootTest
@RunWith(SpringJUnit4ClassRunner.class)
public class TaskTest {
    @Autowired
    private TaskDaoService taskDaoService;

    @Test
    public void create(){
        Task task = taskDaoService.create(Task.builder().completed(true).description("TEST").title("SPRING BOOT TEST").build());
        Assert.assertFalse(ObjectUtils.isEmpty(task));
    }
}
