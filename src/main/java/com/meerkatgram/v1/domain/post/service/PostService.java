package com.meerkatgram.v1.domain.post.service;

import com.meerkatgram.v1.domain.post.request.PostIndexRequestDTO;
import org.springframework.stereotype.Service;

@Service
public class PostService {
        public String getPagination(PostIndexRequestDTO postIndexRequestDTO) {
            // 가독성 높인 버전
            int page = postIndexRequestDTO.page();
            int limit = postIndexRequestDTO.limit();
            int offset = page * limit;

            // page가 '0'일 경우 1페이지 반환
            // int offset = postIndexRequestDTO.page() * postIndexRequestDTO.limit();

            return String.format("서비스: %d", postIndexRequestDTO.page());
        }
}
