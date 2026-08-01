package org.example.template_sof3062.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class BookResponse {

    private Long id;
    private String title;
    private String author;
    private double price;
    private String isbn;
}
