package com.example.library.model.dto.request;

import jakarta.validation.constraints.Min;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class BookPatchRequest {

    private String title;
    private String author;
    private String category;

    @Min(value = 0, message = "Số lượng phải >= 0")
    private Integer quantity;
}
