package com.giggi.esp32test.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import com.giggi.esp32test.entity.Command;
import com.giggi.esp32test.repository.CommandRepository;
import com.giggi.esp32test.service.CommandService;

@Service
@Transactional
@RequiredArgsConstructor
public class CommandServiceImpl implements CommandService {

    private final CommandRepository commandRepository;
    private static Command command = new Command();

    @Override
    public Command save(Command command) {
        CommandServiceImpl.command = command;
        return command;
        //return commandRepository.save(command);
    }

    @Override
    public Command findLast() {
        return command;
    }
}