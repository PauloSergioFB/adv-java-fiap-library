package br.com.fiap.tds.tdsq.library.domainmodel;

import java.util.Objects;
import java.util.Set;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "POSTS")
@NoArgsConstructor
@AllArgsConstructor
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private @Setter @Getter UUID id;

    @Column(name = "TITLE", length = 100, nullable = false)
    private @Setter @Getter String title;

    @Column(name = "CONTENT", length = 255, nullable = false)
    private @Setter @Getter String content;

    @ManyToOne
    @JoinColumn(name = "USER_ID")
    private @Setter @Getter User user;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "POST_TAGS", joinColumns = @JoinColumn(name = "POST_ID"), inverseJoinColumns = @JoinColumn(name = "TAG_ID"))
    private @Setter @Getter Set<Tag> tags;

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass())
            return false;
        Post post = (Post) o;
        return Objects.equals(id, post.id);
    }

    @Override
    public String toString() {
        return "Post [id=" + id +
                ", title=" + title +
                ", content=" + content +
                ", user=" + user +
                ", tags=" + tags +
                "]";
    }

}
