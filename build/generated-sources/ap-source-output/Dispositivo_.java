import java.time.LocalDate;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Dispositivo.class)
public abstract class Dispositivo_ {

	public static volatile SingularAttribute<Dispositivo, String> marca;
	public static volatile SingularAttribute<Dispositivo, Integer> numeroSerie;
	public static volatile SingularAttribute<Dispositivo, String> nome;
	public static volatile SingularAttribute<Dispositivo, Integer> id;
	public static volatile SingularAttribute<Dispositivo, String> modelo;
	public static volatile SingularAttribute<Dispositivo, LocalDate> dataAquisicao;

	public static final String MARCA = "marca";
	public static final String NUMERO_SERIE = "numeroSerie";
	public static final String NOME = "nome";
	public static final String ID = "id";
	public static final String MODELO = "modelo";
	public static final String DATA_AQUISICAO = "dataAquisicao";

}

