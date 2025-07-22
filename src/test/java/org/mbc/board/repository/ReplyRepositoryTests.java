package org.mbc.board.repository;


import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.mbc.board.domain.Board;
import org.mbc.board.domain.Reply;
import org.mbc.board.dto.BoardListReplyCountDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Log4j2
public class ReplyRepositoryTests {

    @Autowired // 필드 선언
    private ReplyRepository replyRepository;
    @Autowired
    private BoardRepository boardRepository;

    @Test
    public void testInsert() {
        // 댓글 등록 test용 코드

        Long bno = 100L; //db에 있는지 확인 필요

        // 100번 게시물에 댓글을 넣어보자

        Board board = Board.builder().bno(bno).build();

        Reply reply = Reply.builder()
                .board(board)
                .replyText("repository TEST")
                .replyer("repository")
                .build();
        //100번게시물 댓글 생성

        replyRepository.save(reply); // insert into ~ where bno = 100;

//        Hibernate:
//        insert  into
//
//        reply
//                (board_bno, moddate, regdate, reply_text, replyer)
//        values
//                (?, ?, ?, ?, ?)
    }

        @Test
        @Transactional
        public void testBoardReplies(){
            Long bno = 100L;

            Pageable pageable = PageRequest.of(0, 10, Sort.by("rno").descending());
            //                  페이징 처리요청     0페이지       10개 리스트          rno  내림차순

            Page<Reply> result = replyRepository.listOfBoard(bno, pageable);
            //JPQL를 이용한 select 처리용 코드

            result.getContent().forEach(reply -> {
                log.info(reply);
            });
//            Hibernate:
//            select
//            r1_0.rno,
//                    r1_0.board_bno,
//                    r1_0.moddate,
//                    r1_0.regdate,
//                    r1_0.reply_text,
//                    r1_0.replyer
//            from
//            reply r1_0                 // reply 테이블
//            where
//            r1_0.board_bno=?
//                    order by
//            r1_0.rno desc              // 정렬조건
//            limit                      // paging처리
//                    ?

            // Entity에서 ToString 조건(Board=Exclude) 주석처리 후 결과

//          Could not initialize proxy [org.mbc.board.domain.Board#100] - no session
//          연관된 모든 테이블을 query해버리기 때문에 Session이 끊겨 no session오류가 발생.
//          단, @Transactional 처리를 하면 Session을 이어오지만 모든 연결된 table을 다 query해서 가져오게 된다.(db부하증가)
//          객체처리가 용이하다는 장점이 있지만, db에 과도한 부하를 줄 수 있는 단점이 있다.(Query때 마다 모두 다 가져오기 때문)
    }

    @Test
    public void testSearchReplyCount(){

        String[] types = {"t","c","w"}; // 제목, 내용, 작성자

        String keyword = "1";           // 제목, 내용, 작성자에 1값을 찾는다

        Pageable pageable = PageRequest.of(0, 10, Sort.by("bno").descending());

        Page<BoardListReplyCountDTO> result = boardRepository.searchWithReplyCount(types, keyword, pageable);

        log.info(result.getTotalPages());       // 10
        log.info(result.getNumber());       // 0
        log.info(result.getSize() );     // 10
        log.info(result.hasPrevious() +":"+result.hasNext());          // true
        result.getContent().forEach(board->log.info(board));

    }


}
