package com.example.helpdesk.ai;

import com.example.helpdesk.domain.Category;
import com.example.helpdesk.domain.Priority;

public record Triage(Category category, Priority priority) {
}