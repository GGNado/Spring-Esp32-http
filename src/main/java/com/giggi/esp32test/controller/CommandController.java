package com.giggi.esp32test.controller;

import com.giggi.esp32test.dto.request.command.CommandCreateRequestDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.giggi.esp32test.entity.Command;
import com.giggi.esp32test.service.CommandService;

@RestController
@RequestMapping("/api/commands")
@RequiredArgsConstructor
public class CommandController {
    private final CommandService commandService;

    @PutMapping()
    public ResponseEntity<?> updateCommand(
            @RequestParam String command_type,
            @RequestParam Double duty
    ) {

        commandService.save(
                Command.builder()
                        .commando_type(command_type)
                        .duty(duty)
                        .build()
        );

        return ResponseEntity.ok().build();
    }

    @GetMapping()
    public ResponseEntity<?> getLast(){
        return ResponseEntity.ok().body(
                commandService.findLast()
        );
    }
}