package com.auth_recall.web;

import com.auth_recall.JoinService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Slf4j
public class JoinController {

    private final JoinService joinService;


    @PostMapping("/join")
    public String joinProcess(
            //@RequestBody
            JoinDTO joinDTO
    ) {
        log.info(joinDTO.getUsername());

        joinService.joinProcess(joinDTO);

        return "ok";
    }
}
