package com.example.backend.service.impl.group;

import com.example.backend.dto.GroupDto;
import com.example.backend.entity.Course;
import com.example.backend.entity.Group;
import com.example.backend.entity.User;
import com.example.backend.repository.CourseRepo;
import com.example.backend.repository.GroupRepo;
import com.example.backend.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GroupServiceImpl implements GroupService {

    private final GroupRepo groupRepo;
    private final CourseRepo courseRepo;
    private final UserRepo userRepo;

    @Override
    public List<Group> findAll() {
        return groupRepo.findAll();
    }

    @Override
    public void deleteGroup(UUID id) {
        groupRepo.deleteById(id);
    }

    @Override
    public GroupDto createGroup(GroupDto groupDto) {
        try {
            Course course = courseRepo.findById(groupDto.getCourseId())
                    .orElseThrow(() -> new RuntimeException("Course not found"));
            User teacher = userRepo.findById(groupDto.getTeacherId())
                    .orElseThrow(() -> new RuntimeException("Teacher not found"));
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Group group = new Group();
            group.setName(groupDto.getName());
            group.setCourse(course);
            group.setTeacher(teacher);
            group.setStartDate(groupDto.getStartDate() != null ? sdf.parse(groupDto.getStartDate()) : null);
            group.setEndDate(groupDto.getEndDate() != null ? sdf.parse(groupDto.getEndDate()) : null);
            Group savedGroup = groupRepo.save(group);
            return GroupDto.builder()
                    .name(savedGroup.getName())
                    .courseId(savedGroup.getCourse().getId())
                    .teacherId(savedGroup.getTeacher().getId())
                    .startDate(savedGroup.getStartDate() != null ? sdf.format(savedGroup.getStartDate()) : null)
                    .endDate(savedGroup.getEndDate() != null ? sdf.format(savedGroup.getEndDate()) : null)
                    .build();

        } catch (Exception e) {
            throw new RuntimeException("Error creating group: " + e.getMessage());
        }
    }

    @Override
    public GroupDto updateEndDate(UUID groupId, Date endDate) {
        Group group = groupRepo.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Group not found"));

        group.setEndDate(endDate);
        Group updated = groupRepo.save(group);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        return GroupDto.builder()
                .name(updated.getName())
                .courseId(updated.getCourse().getId())
                .teacherId(updated.getTeacher().getId())
                .startDate(updated.getStartDate() != null ? sdf.format(updated.getStartDate()) : null)
                .endDate(updated.getEndDate() != null ? sdf.format(updated.getEndDate()) : null)
                .build();
    }
}