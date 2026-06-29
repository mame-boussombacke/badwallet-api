package com.badwallet.api.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.util.List;

@Data @NoArgsConstructor @AllArgsConstructor
public class PayFacturesRequest {
    @NotBlank private String phoneNumber;
    @NotBlank private String serviceName;
    @NotEmpty private List<String> factureReferences;
}
