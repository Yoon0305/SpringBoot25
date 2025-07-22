package org.mbc.board.domain;


import jakarta.persistence.*;
import lombok.*;

@Entity // 테이블 관리용 객체
@Getter // Getter용
@Builder //Setter대신 Builder 이용 AllArgsConstructor,NoArgsConstructor 필요
@AllArgsConstructor // 모든 필드 생성자 처리
@NoArgsConstructor // 기본 생성자 용
@ToString/*(exclude = "board")*/ //board 제외하고 나머지 toString 처리.(이미 객체로 처리되어 있기 때문)
@Table(name="Reply", indexes = {@Index(name="idx_reply_board_bno", columnList = "board_bno")})
//빠른 조회를 위한 indexing 처리, fk로 지정된 필드를 사용
public class Reply extends BaseEntity { // extends BaseEntity 등록 수정일 처리용

    @Id // pk 설정
    @GeneratedValue(strategy = GenerationType.IDENTITY) //mysql상의 sequence generation type
    private Long rno; // 댓글 번호

    // 지연 로딩, ManyToOne 으로 fk 설정
    // FetchType.LAZY 는 no session이라는 예외가 발생한다. -> @Transactional 코드를 통해 DB에 대한 연결을 다시 해줘야 함.
    // FetchType.EAGER 는 연결된 모든 테이블상의 값을 가져온다 -> DB에 부하가 걸린다.
    @ManyToOne(fetch = FetchType.LAZY)
    private Board board; // 게시글
    // Reply 테이블을 생성하면서 Board에 id값을 확인하여 fk로 선언함.

    private String replyText; // 댓글 내용

    private String replyer; // 댓글 작성자

    // 등록, 수정 날짜는 BaseEntity로부터 상속받아 처리


    ///  프로젝트 실행 시, 별도의 reply 관련 테이블이 생성 및 fk 설정이 되기때문에
    ///  별도의 repository를 통해 관리해야 할 필요가 있음 (별도의 CRUD가 진행되기 때문)


}
