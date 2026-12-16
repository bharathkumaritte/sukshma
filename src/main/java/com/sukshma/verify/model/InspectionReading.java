package com.sukshma.verify.model;
import jakarta.persistence.*;
@Entity @Table(name="inspection_readings")
public class InspectionReading {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private VerificationRequest request;
 private String testPoint; private double referenceValue; private double observedValue; private double tolerance; private double errorValue; private boolean withinTolerance;
 @Column(length=1000) private String remarks;
 public Long getId(){return id;} public VerificationRequest getRequest(){return request;} public void setRequest(VerificationRequest v){request=v;}
 public String getTestPoint(){return testPoint;} public void setTestPoint(String v){testPoint=v;} public double getReferenceValue(){return referenceValue;} public void setReferenceValue(double v){referenceValue=v;}
 public double getObservedValue(){return observedValue;} public void setObservedValue(double v){observedValue=v;} public double getTolerance(){return tolerance;} public void setTolerance(double v){tolerance=v;}
 public double getErrorValue(){return errorValue;} public void setErrorValue(double v){errorValue=v;} public boolean isWithinTolerance(){return withinTolerance;} public void setWithinTolerance(boolean v){withinTolerance=v;}
 public String getRemarks(){return remarks;} public void setRemarks(String v){remarks=v;}
}
