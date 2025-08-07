package study.min.myblog.domain.Article.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import study.min.myblog.domain.Article.Article;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ArticleResponse {
    private String title;
    private String content;

    public ArticleResponse(Article article){
        this.title = article.getTitle();
        this.content = article.getContent();
    }
}
