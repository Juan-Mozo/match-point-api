package com.juanimozo.match_point_api.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import com.juanimozo.match_point_api.domain.keys.MatchSetId;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@IdClass(MatchSetId.class)
@Table(name = "match_sets")
public class MatchSetEntity {
    @Id
    @Column(name = "set_number", nullable = false)
    private Integer setNumber;

    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "match_id", nullable = false)
    private MatchEntity match;

    @Column(nullable = false, name = "team_1_score")
    private Integer team1Score;

    @Column(nullable = false, name = "team_2_score")
    private Integer team2Score;
}