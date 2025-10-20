package com.yeditepe.firstapp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode
public class Community {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private  String description;
    @ManyToMany (mappedBy = "communities")
    Set<User> users;
    public Community () {}
}
