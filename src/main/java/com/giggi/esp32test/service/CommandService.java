package com.giggi.esp32test.service;

import java.util.List;

import com.giggi.esp32test.entity.Command;

public interface CommandService {
    Command save(Command command);

    Command findLast();
}