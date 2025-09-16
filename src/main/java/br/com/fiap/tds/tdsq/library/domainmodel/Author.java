package br.com.fiap.tds.tdsq.library.domainmodel;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Author {

    private @Setter @Getter @EqualsAndHashCode.Include Long id;

    private @Setter @Getter String name;

    private @Setter @Getter String email;

}
