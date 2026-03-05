//package com.example.classwork16.entity;
//
//import jakarta.persistence.*;
//import jakarta.validation.constraints.*;
//import org.hibernate.annotations.Check;
//import org.hibernate.annotations.CreationTimestamp;
//import org.hibernate.annotations.UpdateTimestamp;
//import org.hibernate.validator.constraints.Range;
//import org.jspecify.annotations.NonNull;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//
//
//enum Role {
//    USER,
//    ADMIN,
//    MANAGER,
//    MODERATOR
//}
//
//@Entity
//@Table(name = "baku")
//@Check(constraints = "age>0 AND age<100")
//public class Ticket {
//
//    @Enumerated(EnumType.STRING)
//    private Role role;
//
//    @Transient  // не сохраняется в бд
//    private Integer age;
//
//
//    public Integer getAge() {
//        return LocalDate.now().getYear() - bithday.getYear();
//    }
//
//    @CreationTimestamp
//    private LocalDateTime created;
//
//
//    @UpdateTimestamp
//    private LocalDateTime updated;
//
//    @Temporal(TemporalType.DATE)
//    private LocalDate bithdate;
//
//    private LocalDate bithday;
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
////    @SequenceGenerator(initialValue = 10,allocationSize = 5)
//    private Long id;
//
//    @Column(name = "firstname", length = 50, nullable = false, unique = true,
//            columnDefinition = "NVARCHAR(50)")
//    private String name;
//    private String description;
//
//    @NonNull // null нельзя
////    @NotEmpty // null,"", нельзя
//    @NotBlank //null,"","   " нельзя
//    private String lastname;
//
//    @Past(message = "дата должна быть в прошлом")
//
//    @PastOrPresent(message = "дата должна быть в прошлом или настоящем")
//    @Future(message = "будущее")
//    @FutureOrPresent(message = "будущее и настоящее")
//    LocalDate birthday;
//
//
//    @Size(min = 1, max = 50)//для string
//    @Range//для int
//
////            @Positive
////            @Negative
////            @PositiveOrZero
////            @NegativeOrZero
//    int count;
//
//
////    @Column(precision = 10,scale = 2)//12345678.90
////    private  Double salary;
//
//
//}


