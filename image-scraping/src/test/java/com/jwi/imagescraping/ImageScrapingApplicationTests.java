package com.jwi.imagescraping;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
class ImageScrapingApplicationTests {
    @Autowired     // 디렉토리가 다르기 때문에 HtmlSource를 모른다. 그것을 Autowired가 이어줌.
    HtmlSourceService htmlSourceService;   // 무엇으로 테스트할꺼니?

    @Test
    void contextLoads() {
        String keyword = "이세희";
        try { // 우선 시도할게
            htmlSourceService.getHtml(keyword);
        } catch (Exception e) { // Exception > Exit 출구
            System.out.println(e);
        }
    }

}
