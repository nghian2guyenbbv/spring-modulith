package com.modulith.demo.article.internal;

import com.modulith.demo.article.api.ArticleSearchService;
import org.springframework.stereotype.Service;

@Service
public class ArticleSearchServiceImpl implements ArticleSearchService {
  @Override
  public String searchArticle() {
    return "ARTICLE 123";
  }
}
