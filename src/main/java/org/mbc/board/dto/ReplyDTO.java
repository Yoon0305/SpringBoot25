package org.mbc.board.dto;


import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class ReplyDTO { //REST방식의 객체 처리용
    
    private Long rno; // 댓글용 번호

    @NotNull //필수값 (Null만 허용하지 않는다) -> "" (X) , " "(O)
    private Long bno; // 게시글 fk(foreign key)용

               // https://sanghye.tistory.com/36
    @NotEmpty // Null, "" 모두 허용하지 않음.  => NotNull 보다 강화된 성격의 검증 조건, 띄어쓰기는 가능. 띄어쓰기 차단 -> @NotBlank
    private String replyText; // 댓글내용

    @NotEmpty
    private String replyer; // 댓글 작성자
    
    private LocalDateTime regDate, modDate; // 등록일, 수정일
    
}
