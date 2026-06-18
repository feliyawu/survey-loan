package com.example.survey.entity.shared;

import lombok.*;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@ToString
@Entity
@Table(name = "interest")
@Getter
@Setter
@NoArgsConstructor
public class Interest {
    @Column(name = "interest_id")
    @javax.persistence.Id
    @GeneratedValue(generator = "system-uuid")
    @GenericGenerator(name = "system-uuid", strategy = "uuid")
    private String interestId;

    private Double interest;

    @ManyToOne
    @JoinColumn(name = "loan_id")
    private LoanType loanId;

    @ManyToOne
    @JoinColumn(name = "installment_type_id")
    private InstallmentType installmentId;

    @ManyToOne
    @JoinColumn(name = "time_id")
    private Time timeId;
}