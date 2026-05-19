package com.bsaa.bow.capaslab4.dto.response;

import lombok.*;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GeneralResponse<T> {

    private String message;

    private int status;

    private String httpStatus;

    private LocalDateTime timestamp;

    private String path;

    private T data;
}
