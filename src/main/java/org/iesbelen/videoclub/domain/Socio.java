package org.iesbelen.videoclub.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Socio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String dni;

    private String nombre;

    private String apellidos;

    @OneToOne(mappedBy = "socio", cascade = CascadeType.ALL)
    private Tarjeta tarjeta;

    public void setTarjeta(Tarjeta tarjeta) {
        this.tarjeta = tarjeta;
        if (tarjeta != null) {
            tarjeta.setSocio(this);
        }
    }
}
