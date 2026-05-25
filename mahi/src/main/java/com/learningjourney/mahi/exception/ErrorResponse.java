package com.learningjourney.mahi.exception;

import java.time.LocalDateTime;

public record ErrorResponse (
    boolean success,
    String message,
    LocalDateTime dateTime

)
{


}
