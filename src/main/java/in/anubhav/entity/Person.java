package in.anubhav.entity;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.GenericGenerators;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString

@Entity
@Table(name = "person", schema = "JpaPracticeCustomGenerator")
public class Person {

	@Id
	@GenericGenerator(strategy = "in.anubhav.seqGen.CustomGenerator", name = "person_id_seq")
	@GeneratedValue(generator = "person_id_seq")
	private String personId;
	private String name;
	private String phNo;

}
