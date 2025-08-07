package study.min.myblog.domain.Article.dao;

import jakarta.transaction.Transactional;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import study.min.myblog.domain.Article.Article;
import study.min.myblog.domain.Article.dto.UpdateArticleRequest;
import study.min.myblog.domain.Article.repository.ArticleRepository;

@Slf4j
@RequiredArgsConstructor
@Component
public class ArticleDao {
    private final ArticleRepository articleRepository;

    public Article save(Article article) {
        log.info("글 저장 중");
        Article savedArticle = articleRepository.save(article);
        log.info("글 저장 완료");

        return savedArticle;
    }

    public List<Article> findAll() {
        return articleRepository.findAll();
    }

    public Article findById(long id) {
        return articleRepository.findById(id)
            .orElseThrow(()-> new IllegalArgumentException("not found: " + id));
    }

    public void delete(long id){
        articleRepository.deleteById(id);
    }

    @Transactional // 트랜잭션 메서드
    public Article update(long id, UpdateArticleRequest request) {
        Article article = articleRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("not found: " + id));

        article.update(request.getTitle(), request.getContent());

        return article;
    }
}
