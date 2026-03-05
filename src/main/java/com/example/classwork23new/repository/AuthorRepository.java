package com.example.classwork23new.repository;


//import com.example.classwork23.dto.AuthorDto;
import com.example.classwork23new.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


//Repository
//CrudRepository
//PagingAndSortRepository
//JpaRepository




//@Repository
//public interface AuthorRepository extends CrudRepository<Author,Long> {
//}

//PagingAndSortingRepository
//findAll Sort
//findAll Pageable
//@Repository
//public interface AuthorRepository extends PagingAndSortingRepository<Author,Long>{
//
//}


//JpaRepository

@Repository
public interface AuthorRepository extends JpaRepository<Author,Long> {

    List<Author> findByEmail(String email);


    List<Author> findByAgeBetween(Integer ageAfter, Integer ageBefore);


    @Query(value = "select  * from Author  where age> :age",nativeQuery = true)
    List<Author>lalalala(Integer age);


//    @Procedure(name = " EXEC UpdateAllAuthorsStatus") //1 способ
      @Query(value = "execute UpdateAllAuthorsStatus",nativeQuery = true) //2 способ

      void updateAllAuthorsStatus();

//@Modifying
//    @Query(value = "update Author set age=0  where age> :age",nativeQuery = true)
//    List<Author>updation(Integer age);


//    @Modifying
//    @Query(value = "select new com.example.classwork21.dto.AuthorDto(a.id,a.name) from Author a ")
//    List<AuthorDto>findAllDto();
}
