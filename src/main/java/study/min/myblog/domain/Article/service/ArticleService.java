package study.min.myblog.domain.Article.service;

import java.util.List;
import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import study.min.myblog.domain.Article.Article;
import study.min.myblog.domain.Article.dao.ArticleDao;
import study.min.myblog.domain.Article.dto.AddArticleRequest;
import study.min.myblog.domain.Article.dto.UpdateArticleRequest;

@Slf4j
@RequiredArgsConstructor
@Service
public class ArticleService {
    private final ArticleDao articleDao;

    public Article save(AddArticleRequest articleRequest) {
        return articleDao.save(articleRequest.toEntity());
    }

    public List<Article> findAll() {
        return articleDao.findAll();
    }

    public Article findById(long id) {
        return articleDao.findById(id);
    }

    public void delete(long id){
        articleDao.delete(id);
    }

    public Article update(long id, UpdateArticleRequest request) {
        return articleDao.update(id, request);
    }
}
