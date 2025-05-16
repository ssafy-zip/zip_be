package com.ssafy.BaeAndChoi.news.repository;

import com.ssafy.BaeAndChoi.news.domain.News;
import org.springframework.data.jpa.repository.JpaRepository;


public interface NewsRepository extends JpaRepository<News, Integer> {
    boolean existsByLink(String link);
}
