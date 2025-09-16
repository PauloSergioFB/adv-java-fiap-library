package br.com.fiap.tds.tdsq.library.domainmodel;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
public class Book {

    private @Setter @Getter @EqualsAndHashCode.Include Long id;

    private @Setter @Getter String title;

    private @Setter @Getter String isbn;

    private @Setter @Getter LocalDate publishedDate;

    private @Setter @Getter Author author;

    private @Setter @Getter Category category;

    private @Setter @Getter String summary;

    private @Setter @Getter String coverFileName;

}
