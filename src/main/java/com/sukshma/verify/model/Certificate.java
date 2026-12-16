package com.sukshma.verify.model;
import jakarta.persistence.*; import java.time.LocalDate;
@Entity @Table(name="certificates")
public class Certificate {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true) private String certificateNumber;
 @OneToOne(optional=false) private VerificationRequest request;
 private LocalDate issueDate=LocalDate.now(); private LocalDate validUntil; private boolean revoked=false;
 public Long getId(){return id;} public String getCertificateNumber(){return certificateNumber;} public void setCertificateNumber(String v){certificateNumber=v;}
 public VerificationRequest getRequest(){return request;} public void setRequest(VerificationRequest v){request=v;} public LocalDate getIssueDate(){return issueDate;} public LocalDate getValidUntil(){return validUntil;} public void setValidUntil(LocalDate v){validUntil=v;}
 public boolean isRevoked(){return revoked;} public void setRevoked(boolean v){revoked=v;}
}
