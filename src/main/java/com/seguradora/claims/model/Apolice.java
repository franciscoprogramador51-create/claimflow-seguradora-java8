// No topo do arquivo Apolice.java, adicione os imports:
import javax.persistence.*;
import java.util.ArrayList;

// Em cima da classe:
@Entity
public class Apolice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Este é o relacionamento que combinamos:
    @OneToMany(cascade = CascadeType.ALL)
    private List<Segurado> segurados = new ArrayList<>(); 
    
    // ... restante do código que já fizemos ...
}