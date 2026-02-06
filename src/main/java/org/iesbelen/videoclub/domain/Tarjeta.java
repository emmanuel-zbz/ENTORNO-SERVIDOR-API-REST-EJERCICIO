package org.iesbelen.videoclub.domain;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "tarjeta")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Getter
@Setter
public class Tarjeta {

    @Id
    @Column(name = "id_tarjeta")
    private Long id;

    private Date caducidad;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id_tarjeta")
    private Socio socio;
}
