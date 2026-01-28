package com.example.greenTrack.dao.entity;

import com.example.greenTrack.utils.StatusApparatus;
import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Table(name = "apparatus")
@Data
public class ApparatusEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name ="apparatus_id")
    private UUID id;

    @Column(unique = true)
    private String name;


    @Column
    private String type;

    @Column
    private String mark;

    @Column
    @Enumerated(EnumType.STRING)
    private StatusApparatus state;

    @Column
    private Boolean isActive;
}
