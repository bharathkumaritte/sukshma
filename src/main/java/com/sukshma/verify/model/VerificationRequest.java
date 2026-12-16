package com.sukshma.verify.model;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="verification_requests")
public class VerificationRequest {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true) private String requestNumber;
 @ManyToOne(optional=false) private Instrument instrument; @ManyToOne(optional=false) private AppUser customer;
 @ManyToOne private AppUser officer; @Enumerated(EnumType.STRING) private RequestStatus status=RequestStatus.SUBMITTED;
 private LocalDateTime createdAt=LocalDateTime.now(); private LocalDateTime updatedAt=LocalDateTime.now(); @Column(length=1000) private String adminRemarks;
 public Long getId(){return id;} public String getRequestNumber(){return requestNumber;} public void setRequestNumber(String v){requestNumber=v;}
 public Instrument getInstrument(){return instrument;} public void setInstrument(Instrument v){instrument=v;} public AppUser getCustomer(){return customer;} public void setCustomer(AppUser v){customer=v;}
 public AppUser getOfficer(){return officer;} public void setOfficer(AppUser v){officer=v;} public RequestStatus getStatus(){return status;} public void setStatus(RequestStatus v){status=v;updatedAt=LocalDateTime.now();}
 public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getUpdatedAt(){return updatedAt;} public String getAdminRemarks(){return adminRemarks;} public void setAdminRemarks(String v){adminRemarks=v;}
}
