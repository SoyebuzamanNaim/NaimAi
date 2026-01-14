package com.example.naimai;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class NaimAiApplicationTests {

    @Autowired
    private AiService aiService;

    @Test
    void testAi(){
        String answer=aiService.message("bhai kemon asen?");
        IO.println(answer);
    }

}
