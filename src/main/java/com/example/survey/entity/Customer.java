package com.example.survey.entity;

import com.example.survey.entity.shared.Occupation;
import com.example.survey.entity.shared.SupportingDocument;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "mst_customer")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
    @Column(name = "customer_id")
    @javax.persistence.Id
    @GeneratedValue(generator = "system-uuid")
    @GenericGenerator(name = "system-uuid", strategy = "uuid")
    private String customerId;

    @Column(unique = true)
    private String nik;

    private String email;

    @Column(name = "full_name")
    private String fullName;

    @Column(name = "birth_place")
    private String birthPlace;

    @Column(name = "birth_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date birthDate;

    private String gender;

    @Column(name = "marital_stat")
    private String maritalStatus;
    private String religion;

    @Column(name = "phone_number")
    private String phoneNumber;
    private String address;
    private String rt;
    private String rw;
    private String ward;
    private String district;
    private String city;
    private String province;
    @Column(name = "office_location")
    private String officeLocation;
    @Column(name = "postal_code")
    private String postalCode;
    @ManyToOne
    @JoinColumn(name = "occupation_id")
    private Occupation occupationType;
    @OneToMany(mappedBy = "customer")
    @JsonIgnoreProperties("customer")
    private List<SupportingDocument> supportingDocument;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private AppUser userId;

    private Boolean isDelete = false;
}