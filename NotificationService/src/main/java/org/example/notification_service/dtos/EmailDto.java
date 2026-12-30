package org.example.notification_service.dtos;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class EmailDto {
    private String to;
    private String subject;
    private String body;
    private String from;
}
