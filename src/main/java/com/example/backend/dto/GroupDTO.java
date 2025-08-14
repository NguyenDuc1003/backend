package com.example.backend.dto;

import java.util.List;

public class GroupDTO {
    private Long groupId;
    private String groupName;
    private Long boardId; // Đơn giản hóa ánh xạ
    private List<TaskDTO> tasks; // Optional: truyền kèm task nếu cần

    public Long getGroupId() {
        return groupId;
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public Long getBoardId() {
        return boardId;
    }

    public void setBoardId(Long boardId) {
        this.boardId = boardId;
    }

    public List<TaskDTO> getTasks() {
        return tasks;
    }

    public void setTasks(List<TaskDTO> tasks) {
        this.tasks = tasks;
    }
}
