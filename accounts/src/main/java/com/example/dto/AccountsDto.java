package com.example.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Schema(
        name = "Accounts",
        description = "Схема для хранения информации об учетной записи"
)
public class AccountsDto {

    @NotEmpty(message = "AccountNumber не может быть пустым или содержать значение null.")
    @Pattern(regexp="(^$|[0-9]{10})",message = "Номер счета должен состоять из 10 цифр")
    @Schema(
            description = "Account Number of MPEI account", example = "3454433243"
    )
    private Long accountNumber;

    @NotEmpty(message = "Тип учетной записи (AccountType) не может быть пустым или содержать значение null")
    @Schema(
            description = "Тип учетной записи MPEI - платное/бюджетное обучение", example = "Бюджетное"
    )
    private String accountType;

    @NotEmpty(message = "BranchAddress не может быть пустым или содержать значение null")
    @Schema(
            description = "адрес филиала MPEI", example = ""
    )
    private String branchAddress;
}
