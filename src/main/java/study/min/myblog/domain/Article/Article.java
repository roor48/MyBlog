package study.min.myblog.domain.Article;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import study.min.myblog.global.BaseEntity;

@Entity
@Table(name="article")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Article extends BaseEntity {

    @Column(name= "title", nullable = false)
    private String title;

    @Column(name="content", nullable = false)
    private String content;
}
