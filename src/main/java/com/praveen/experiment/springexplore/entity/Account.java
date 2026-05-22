package com.praveen.experiment.springexplore.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "account")
public class Account {

    @Id
    @Column
    private String accountid;

    @Column
    private String accountName;

    @OneToMany(cascade = CascadeType.ALL,mappedBy = "account")
    List<Position> positionList;
}
