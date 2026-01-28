package com.example.greenTrack.dao.entity;

import com.example.greenTrack.utils.StatusCredit;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;
import java.util.UUID;

@Data
@Entity
@Table(name = "credits")
public class CreditEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column
    private Date dateApparatus;
    @Column
    private Date dateReturn;

    @Column
    @Enumerated(EnumType.STRING)
    private StatusCredit state;
    @Column
    private Boolean isActive;

    @ManyToOne
    @JoinColumn(name = "apparatus_id", referencedColumnName = "apparatus_id", nullable = false)
    private ApparatusEntity apparatus;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id" , nullable = false)
    private UserEntity user;





}
