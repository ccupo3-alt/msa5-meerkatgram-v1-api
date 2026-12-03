package com.meerkatgram.v1.domain.post.service;

import com.meerkatgram.v1.domain.post.entity.Post;
import com.meerkatgram.v1.domain.post.mapper.PostMapper;
import com.meerkatgram.v1.domain.post.request.PostIndexRequestDTO;
import com.meerkatgram.v1.domain.post.response.PostPaginationResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor // : 여러 개의 필수 아규먼트를 생성하는 생성자
public class PostService {
        private final PostMapper postMapper;

        // @RequiredArgsConstructor를 입력하면 자동으로 만들어줌
//        public PostService(PostMapper postMapper) {
//            this.postMapper = postMapper;
//        }

        public PostPaginationResponseDTO getPagination(PostIndexRequestDTO postIndexRequestDTO) {
            // 가독성 높인 버전
            int page = postIndexRequestDTO.page();
            int limit = postIndexRequestDTO.limit();
            int offset = page * limit;

            // page가 '0'일 경우 1페이지 반환
            // int offset = postIndexRequestDTO.page() * postIndexRequestDTO.limit();

            // 다음 페이지 여부 확인을 위해 'limit + 1'하여 조회하고 조회 결과의 개수가 limit 보다 클 경우, 다음 페이지 정보가 있다.
            List<Post> pagination = postMapper.pagination(offset, limit + 1);
            boolean hasNext = pagination.size() > limit; // 크면 다음 페이지가 있다.

            PostPaginationResponseDTO postPaginationResponseDTO =
                new PostPaginationResponseDTO(pagination, page, hasNext);

            return postPaginationResponseDTO;
        }
}
