package kz.nurs.springpatterns.entity;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class Employee {
    private Long id;
    private String name;
    private String surname;
}
