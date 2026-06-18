package com.example.survey.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;

@Entity
@Table(name = "data_survey_customer")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SurveyData {
    @Id
    @GeneratedValue(generator = "system-uuid")
    @GenericGenerator(name = "system-uuid", strategy = "uuid")
    private String surveyDataId;
    private String mothersMaidenName;
    private String latestEducationalLevel;
    private Integer dependents;
    private String email;
    private String bankName;
    private String accountName;
    private String accountNumber;

    public SurveyData(String surveyDataId) {
        this.surveyDataId = surveyDataId;
    }

    public String getSurveyDataId() {
        return surveyDataId;
    }

    public void setSurveyDataId(String surveyDataId) {
        this.surveyDataId = surveyDataId;
    }

    public String getMothersMaidenName() {
        return mothersMaidenName;
    }

    public void setMothersMaidenName(String mothersMaidenName) {
        this.mothersMaidenName = mothersMaidenName;
    }

    public String getLatestEducationalLevel() {
        return latestEducationalLevel;
    }

    public void setLatestEducationalLevel(String latestEducationalLevel) {
        this.latestEducationalLevel = latestEducationalLevel;
    }

    public Integer getDependents() {
        return dependents;
    }

    public void setDependents(Integer dependents) {
        this.dependents = dependents;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
}
