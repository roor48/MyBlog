package study.min.myblog.domain.Article.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import study.min.myblog.domain.Article.Article;

public interface ArticleRepository extends JpaRepository<Article, Long> {

}
