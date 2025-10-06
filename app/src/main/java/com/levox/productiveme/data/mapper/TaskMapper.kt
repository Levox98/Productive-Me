package com.levox.productiveme.data.mapper

import com.levox.productiveme.data.model.TaskDataEntity
import com.levox.productiveme.domain.model.Task

fun TaskDataEntity.toDomain() = Task(
    id = this.id,
    name = this.name,
    startTime = this.startTime,
    endTime = this.endTime
)

fun List<TaskDataEntity>.toDomain() = this.map { it.toDomain() }

fun Task.toData() = TaskDataEntity(
    name = this.name,
    startTime = this.startTime,
    endTime = this.endTime
)