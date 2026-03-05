package com.activeedgesolution.tasklistmanagement.predicate;

import com.activeedgesolution.tasklistmanagement.model.QTaskEntity;
import com.querydsl.core.types.dsl.BooleanExpression;

public class TaskPredicate {
    public static BooleanExpression titleEqual(String tittle){
        return QTaskEntity.taskEntity.title.equalsIgnoreCase(tittle);
    }
}
