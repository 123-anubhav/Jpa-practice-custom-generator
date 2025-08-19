package in.anubhav.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import in.anubhav.entity.Person;

public interface IPersonRepo extends JpaRepository<Person, Integer> {

}
