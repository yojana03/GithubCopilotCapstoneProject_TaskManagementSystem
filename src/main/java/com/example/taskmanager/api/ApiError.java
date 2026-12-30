package com.example.taskmanager.api;

public record ApiError(int status, String error, String message) {
}
