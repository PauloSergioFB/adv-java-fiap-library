package br.com.fiap.tds.tdsq.library.domainmodel;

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
public class Category {

    private @Setter @Getter @EqualsAndHashCode.Include Long id;

    private @Setter @Getter String name;

}
