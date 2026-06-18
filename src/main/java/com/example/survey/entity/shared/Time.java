package com.example.survey.entity.shared;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "time")
@Getter
@Setter
@NoArgsConstructor
public class Time {

    @Column(name = "time_id")
    @javax.persistence.Id
    @GeneratedValue(generator = "system-uuid")
    @GenericGenerator(name = "system-uuid", strategy = "uuid")
    private String timeId;

    @Column(name = "time")
    private String time;

}