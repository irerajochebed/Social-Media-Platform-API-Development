package com.igire.Social.Media.Platform.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreatePostRequest {

    @NotBlank(message = "Title cannot be blank")
    @Size(min = 10, max = 100, message = "Title must contain between 10 and 100 characters")
    private String title;

    @NotBlank(message = "Content cannot be blank")
    @Size(min = 50, max = 2000, message = "Content must be between 50 and 2000 characters")
    private String content;

    @NotNull(message = "Author ID is required")
    private Long authorId;

    @NotNull(message = "Visibility cannot be null")
    @Pattern(regexp = "PUBLIC|PRIVATE", message = "Visibility must be either PUBLIC or PRIVATE")
    private String visibility;
}
