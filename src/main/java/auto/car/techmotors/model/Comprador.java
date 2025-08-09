package auto.car.techmotors.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Comprador extends Pessoa {

    private String documento;

    @OneToMany(mappedBy = "comprador")
    private List<Venda> compras;
}
