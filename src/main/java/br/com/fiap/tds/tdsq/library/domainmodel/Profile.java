package br.com.fiap.tds.tdsq.library.domainmodel;

import java.util.Objects;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "PROFILES")
@NoArgsConstructor
@AllArgsConstructor
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private @Setter @Getter UUID id;

    @Column(name = "BIO", length = 255, nullable = false, unique = false)
    private @Setter @Getter String bio;

    @Column(name = "PROFILE_PICTURE", length = 255, nullable = true)
    private @Setter @Getter String profilePicture;

    @OneToOne
    @JoinColumn(name = "user_id")
    private @Getter @Setter User user;

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass())
            return false;
        Profile profile = (Profile) o;
        return Objects.equals(id, profile.id);
    }

    @Override
    public String toString() {
        return "Profile [id=" + id +
                ", bio=" + bio +
                ", profilePicture=" + profilePicture +
                ", user=" + user +
                "]";
    }

}
