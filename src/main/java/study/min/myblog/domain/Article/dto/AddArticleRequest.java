package study.min.myblog.domain.Article.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import study.min.myblog.domain.Article.Article;

@Builder
@Getter
@Setter
public class AddArticleRequest {
    private String title;
    private String content;

    public Article toEntity(){
        return Article.builder()
            .title(title)
            .content(content)
            .build();
    }
}
