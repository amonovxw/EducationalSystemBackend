package com.example.backend.controller;

import com.example.backend.dto.GroupDto;
import com.example.backend.service.impl.group.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;


@RestController
@RequestMapping("/api/group")
@RequiredArgsConstructor
public class GroupController {

    private final GroupService groupService;

    @PostMapping("/add")
    public ResponseEntity<?> addGroup(@RequestBody GroupDto dto) {
        try {
            GroupDto createdGroup = groupService.createGroup(dto);
            return ResponseEntity.ok("✅ Group created successfully: " + createdGroup.getName());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("❌ Error: " + e.getMessage());
        }
    }

    @GetMapping("/get")
    public ResponseEntity<?> getAllGroups() {
            return ResponseEntity.ok(groupService.findAll());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteGroup(@PathVariable UUID id) {
        groupService.deleteGroup(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}