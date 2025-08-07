package study.min.myblog.domain.View.controller;

import java.util.List;
import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import study.min.myblog.domain.Article.Article;
import study.min.myblog.domain.Article.service.ArticleService;
import study.min.myblog.domain.View.dto.ArticleListViewResponse;
import study.min.myblog.domain.View.dto.ArticleViewResponse;

@Slf4j
@RequiredArgsConstructor
@Controller
public class ArticleViewController {

    private final ArticleService articleService;

    @GetMapping("/articles")
    public String getArticles(Model model) {
        log.info("articles 접속!");
        List<ArticleListViewResponse> articles = articleService.findAll()
            .stream()
            .map(ArticleListViewResponse::new)
            .toList();
        model.addAttribute("articles", articles); // 블로그 글 리스트 저장

        return "articleList"; // articleList.html 라는 뷰 조회
    }

    @GetMapping("/articles/{id}")
    public String getArticle(@PathVariable Long id, Model model) {
        log.info("글 상세보기 접속!: {}", id);

        Article article = articleService.findById(id);
        model.addAttribute("article", new ArticleViewResponse(article));

        return "article";
    }

    @GetMapping("/new-article")
    // id 키를 가진 쿼리 파라미터의 값을 id 변수에 매핑(id는 없을 수도 있음)
    public String newArticle(@RequestParam(required = false) Long id, Model model) {
        log.info("새로운 글 쓰기 접속!");

        if(id == null) {
            model.addAttribute("article", new ArticleViewResponse());
        }else { // id가 없으면 수정
            Article article = articleService.findById(id);
            model.addAttribute("article", new ArticleViewResponse(article));
        }

        return "newArticle";
    }
}
