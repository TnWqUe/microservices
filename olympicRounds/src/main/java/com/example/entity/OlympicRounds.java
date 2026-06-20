package com.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Date;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "olympic_rounds")
public class OlympicRounds extends  BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name="olympic_round_id")
    private Long olympicRoundId;

    @Column(name="mobile_number")
    private String mobileNumber;

    @Column(name="olympic_round_number")
    private Long olympicRoundNumber;

    @Column(name="name")
    private String name;

    @Column(name="url")
    private String url;

    @Column(name="round_quantity")
    private Integer roundQuantity;

    @Column(name="round_number")
    private Integer roundNumber;

    @Column(name="registration_start")
    private LocalDate registrationStart;

    @Column(name="registration_end")
    private LocalDate registrationEnd;

    @Column(name="round_start")
    private LocalDate roundStart;

    @Column(name="round_end")
    private LocalDate roundEnd;

    @Column(name="format")
    private String format;

    @Column(name="round_level")
    private String roundLevel;

    @Column(name="main_lang")
    private String mainLang;

    @Column(name="comment")
    private String comment;
}
