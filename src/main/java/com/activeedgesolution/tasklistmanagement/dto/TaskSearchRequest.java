package com.activeedgesolution.tasklistmanagement.dto;

import com.activeedgesolution.tasklistmanagement.dto.request.PagingRequest;
import lombok.Data;

@Data
public class TaskSearchRequest extends PagingRequest {
    private String title;
}
