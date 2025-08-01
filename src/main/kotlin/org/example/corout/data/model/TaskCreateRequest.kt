package org.example.corout.data.model

import jakarta.validation.constraints.NotBlank
import org.example.corout.data.Priority
import java.time.LocalDateTime

data class TaskCreateRequest(
    @NotBlank(message = "Task description can't be empty")
    val description: String,

    val isReminderSet: Boolean,

    val isTaskOPen: Boolean,

    @NotBlank(message = "Task created_on can't be empty")
    val createdOn: LocalDateTime,

    val priority: Priority
)
