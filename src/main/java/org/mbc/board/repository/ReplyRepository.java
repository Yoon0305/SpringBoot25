package org.mbc.board.repository;

import org.mbc.board.domain.Reply;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ReplyRepository extends JpaRepository<Reply, Long> {
    // db에서 crud를 처리하는 jpa

    // .save() pk가 없으면 insert, pk가 있으면 update
    // .findById(rno)   1개의 댓글을 가져옴
    // .deleteById(rno) 1개의 게시물 삭제됨

    // 댓글도 Paging 처리가 필요함.
    @Query("select r from Reply r where r.board.bno = :bno")
    Page<Reply> listOfBoard(Long bno, Pageable pageable);
    // listOfBoard(100, pageable);
}
