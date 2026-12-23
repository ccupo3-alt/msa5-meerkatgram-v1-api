package com.meerkatgram.v1.domain.user.request;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record SignUpRequestDTO(
    @NotBlank
    @Pattern(regexp = "^(?=.{1,100}$)[0-9a-zA-Z](?!.*?[\\-_.]{2})[a-zA-Z0-9\\-_.]{2,63}@[0-9a-zA-Z](?!.*?[\\-_.]{2})[a-zA-Z0-9\\-_.]{2,63}\\.[a-zA-Z]{2,10}$")
    String email,

    @NotBlank
    @Pattern(regexp = "^[0-9a-zA-Z!@#$%^&*()_]{8,20}$")
    String password,

    String confirmPassword,

    @NotBlank
    @Pattern(regexp = "^[0-9a-zA-Z가-힣_]{1,20}$")
    String nickname,

    @NotBlank
    @Size(max = 255)
    String profile
) {
    @AssertTrue // 아래 메소드의 결과가 true일 경우 통과
    public boolean isConfirmPassword() { // is필드명 은 관습을 넘어선 규칙처럼 작용함
        if (this.password == null || this.confirmPassword == null) {
            return false;
        }
        return this.confirmPassword.equals(this.password);
    }
}
