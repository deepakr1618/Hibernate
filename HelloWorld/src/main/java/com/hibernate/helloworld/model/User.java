package com.hibernate.helloworld.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDate;

@Entity
@Data
@ToString
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "my_seq")
    @TableGenerator(name = "my_seq", table = "sequence_table", pkColumnName = "seq_name",
            valueColumnName = "seq_value", pkColumnValue = "my_entity_seq", allocationSize = 1)
    public int id;
    public String name;
    public String role;
    public LocalDate dob;
}
