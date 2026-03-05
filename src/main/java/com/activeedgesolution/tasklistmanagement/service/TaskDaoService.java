package com.activeedgesolution.tasklistmanagement.service;

import com.activeedgesolution.tasklistmanagement.dto.Task;
import com.activeedgesolution.tasklistmanagement.dto.TaskSearchRequest;
import com.activeedgesolution.tasklistmanagement.dto.response.BaseResponse;
import com.activeedgesolution.tasklistmanagement.enums.ResponseCode;
import com.activeedgesolution.tasklistmanagement.model.TaskEntity;
import com.activeedgesolution.tasklistmanagement.predicate.PredicateTools;
import com.activeedgesolution.tasklistmanagement.predicate.TaskPredicate;
import com.activeedgesolution.tasklistmanagement.repository.TaskRepository;
import com.activeedgesolution.tasklistmanagement.util.RestControllerUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskDaoService {
    private final TaskRepository repository;
    private final ModelMapper modelMapper;

    private Task save(Task task){
        TaskEntity entity = modelMapper.map(task, TaskEntity.class);
        return modelMapper.map(repository.save(entity), Task.class);
    }

    public Task create(Task task){
        return save(task);
    }

    public Task getTaskById(Long id){
        return repository.findById(id).map(taskEntity -> modelMapper.map(taskEntity, Task.class)).orElse(null);
    }

    public Task update(Long id, Task task){
        if(!existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No record found for task");
        task.setId(id);
        return save(task);
    }

    public BaseResponse delete(Long id){
        if(!existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No record found for task");
        repository.deleteById(id);
        return new BaseResponse(ResponseCode.SUCCESS.getCode(), ResponseCode.SUCCESS.getMessage());
    }

    private boolean existsById(Long id){
        return repository.existsById(id);
    }

    public Predicate createPredicate(TaskSearchRequest request){
        List<BooleanExpression> booleanExpressionList = new ArrayList<>();
        if(StringUtils.hasText(request.getTitle())){
            booleanExpressionList.add(TaskPredicate.titleEqual(request.getTitle()));
        }
        return PredicateTools.buildPredicate(booleanExpressionList);
    }

    public Page<Task> search(TaskSearchRequest request){
        Predicate predicate = createPredicate(request);
        if(request.getPageNumber() == null || request.getPageNumber() < 2){
            request.setPageNumber(0);
        }else {
            request.setPageNumber(request.getPageNumber() - 1);
        }

        PageRequest pageRequest = RestControllerUtils.createPageRequest(Task.class, request.getPageNumber(), request.getPageSize(), request.getSortBy(), Sort.Direction.DESC);
        return repository.findAll(predicate, pageRequest).map(taskEntity -> modelMapper.map(taskEntity, Task.class));
    }
}
