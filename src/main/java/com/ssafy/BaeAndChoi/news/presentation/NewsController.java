package com.ssafy.BaeAndChoi.news.presentation;

import com.ssafy.BaeAndChoi.news.application.NewsCrawlingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Slf4j
@RestController
@RequestMapping("/api/news")
@RequiredArgsConstructor
public class NewsController {
    private final NewsCrawlingService naverNewsCrawlingService;

    /**
     * @param date ISO 형식(yyyy-MM-dd)으로 입력
     */
    @GetMapping("/crawl")
    public ResponseEntity<String> crawlNews(
            @RequestParam("date")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date
    ) {
        String ymd = date.format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd"));
        log.info("크롤링 시작: {}", ymd);
        naverNewsCrawlingService.crawlNewsByDate(ymd);
        log.info("크롤링 완료: {}", ymd);
        return ResponseEntity.ok("Crawled news for date: " + date);
    }
}
