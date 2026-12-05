package com.privychat;
import jakarta.validation.constraints.*;
public record AuthRequest(@NotBlank @Size(min=3,max=30) String userId,@NotBlank @Size(min=8,max=72) String password){}
