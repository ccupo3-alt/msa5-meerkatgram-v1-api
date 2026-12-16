package com.meerkatgram.v1.domain.post.service;

import com.meerkatgram.v1.domain.post.entity.Post;
import com.meerkatgram.v1.domain.post.entity.PostWithAuthor;
import com.meerkatgram.v1.domain.post.mapper.LikeMapper;
import com.meerkatgram.v1.domain.post.mapper.PostMapper;
import com.meerkatgram.v1.domain.post.request.PostIndexRequestDTO;
import com.meerkatgram.v1.domain.post.response.PostDetailResponseDTO;
import com.meerkatgram.v1.domain.post.response.PostPaginationResponseDTO;
import com.meerkatgram.v1.global.error.constant.CustomErrorCode;
import com.meerkatgram.v1.global.error.custom.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor // : 여러 개의 필수 아규먼트를 생성하는 생성자
public class PostService {
        private final PostMapper postMapper;
    private final LikeMapper likeMapper;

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

//            PostPaginationResponseDTO postPaginationResponseDTO =
//                new PostPaginationResponseDTO(pagination, page, hasNext);
            // 다음 페이지가 있다면 잘라서 페이지네이션을 가져오고 다음 페이지가 없다면 그냥 페이지네이션을 반환한다
            // List.subList(fromIdx, toIndex) :  해당 리스트의 fromIdx부터 toIndex까지 잘라서 반환하는 메서드
            // 만약 없는 인덱스를 전달해주면 예외가 발생하므로 마지막 페이지일 경우는 subList()를 하지 않고, DB 조회 결과를 그대로 사용
            return PostPaginationResponseDTO.from(hasNext ? pagination.subList(0, limit) : pagination, page, hasNext);
        }
        public PostDetailResponseDTO getDetail(Long id) {
            // Optional<T> : 값이 있을 수도 있고 없을 수도 있는 상태를 명시적으로 표현하기 위한 클래스
            //      > Optional<T>.orElseThrow() :
            //        - 결과가 Null일 경우 실행할 처리를 작성하는 메소드
            //        - 결과가 Null이 아닐 경우는 Optional을 벗기고 <T>의 결과를 반환
            // 게시글 조회
            PostWithAuthor post = postMapper.findWithAuthorById(id)
                .orElseThrow(() -> new BusinessException(CustomErrorCode.NOT_FOUND_RESOURCE_ERROR, "이미 삭제된 게시글"));

            // 게시글의 좋아요 갯수 조회
            long likeCount = likeMapper.countByPostId(id);

            // TODO : 로그인 한 유저가 해당 게시글의 좋아요 여부 획득 처리 구현 필요
            boolean liked  = false;

            // TODO : 코멘트 기능 추후에 추가 예정
            return PostDetailResponseDTO.from(post, likeCount, liked);
        }


}
