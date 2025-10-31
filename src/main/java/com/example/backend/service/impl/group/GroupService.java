package com.example.backend.service.impl.group;

import com.example.backend.dto.GroupDto;
import com.example.backend.entity.Group;

import java.util.Date;
import java.util.List;
import java.util.UUID;

public interface GroupService {
    List<Group> findAll();
    void deleteGroup(UUID id);
    GroupDto createGroup(GroupDto groupDto);
    GroupDto updateEndDate(UUID groupId, Date endDate);
}
