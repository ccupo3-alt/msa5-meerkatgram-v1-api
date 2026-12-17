package com.meerkatgram.v1.domain.auth.request;

public record LoginRequestDTO(

    String email,
    String password
) {
}
