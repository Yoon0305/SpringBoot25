package org.mbc.board.controller;


import jakarta.validation.Valid;
import lombok.extern.log4j.Log4j2;
import org.mbc.board.dto.ReplyDTO;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;


@RestController //REST방식을 처리하는 Controller, Path와 return이 달라짐
@RequestMapping("/replies") //  http://localhost:80/replies
@Log4j2
public class ReplyController {
    // 댓글용 Controller, REST방식으로 처리
    // 일반적으로 Controller와 혼용해서 사용됨



    // p528에서 CustomRestAdvice용으로 변경
//    @PostMapping(value="/",consumes = MediaType.APPLICATION_JSON_VALUE) // POST method로 json 으로 처리용
//    public ResponseEntity<Map<String, Long>> register(@RequestBody ReplyDTO replyDTO) {
//        // return 타입이 응답용 객체에 key, value로 전송하게 셋팅
//
//        log.info(replyDTO);
//
//        Map<String, Long> resultMap = Map.of("rno",111L);
//        //                                        KEY     VALUE
//
//        return ResponseEntity.ok(resultMap);        //Return타입은 Front로 연결되지 않음.
//        //                    response200(정상처리)일때 전송하도록 -> {}
//    }

    //C
    @PostMapping(value="/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Map<String,Long> register(
            @Valid @RequestBody ReplyDTO replyDTO, BindingResult bindingResult) throws BindException {
        //  검증용 코드          요청에 들어온 객체              리턴할 객체                예외 처리용
        log.info(replyDTO);

        if(bindingResult.hasErrors()) {
            throw new BindException(bindingResult);
            // 에러가 발생하면 처리하는 용도
        }// 예외처리 if문 종료

        Map<String,Long> resultMap = new HashMap<>();
        resultMap.put("rno",111L);   //리턴 테스트용 코드
        //             key  value
        // Map에 객체를 추가할때 put 메서드 사용함
        return resultMap;

        // keypoint : ReplyDTO를 front에서 수집할 때 @Valid를 적용(Null, "", Empty 조건 등을 검증)
        //            DTO에 @로 설정한 Valid 조건에 문제가 있으면 BindException을 throw
        //            메서드의 return값에 문제가 있으면 @RestControllerAdvice가 예외를 처리
    }


    //R.A


    //R.O


    //U


    //D


}
