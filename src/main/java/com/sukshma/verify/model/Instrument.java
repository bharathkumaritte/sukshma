package com.sukshma.verify.model;
import jakarta.persistence.*; import java.time.LocalDate;
@Entity @Table(name="instruments")
public class Instrument {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name; @Column(nullable=false) private String type;
 @Column(nullable=false,unique=true) private String serialNumber;
 private String manufacturer; private String modelNumber; private String measurementRange; private String unit;
 private LocalDate purchaseDate; private String location; @Column(length=1000) private String description; private boolean active=true;
 @ManyToOne(optional=false) private AppUser owner;
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;} public String getType(){return type;} public void setType(String v){type=v;}
 public String getSerialNumber(){return serialNumber;} public void setSerialNumber(String v){serialNumber=v;} public String getManufacturer(){return manufacturer;} public void setManufacturer(String v){manufacturer=v;}
 public String getModelNumber(){return modelNumber;} public void setModelNumber(String v){modelNumber=v;} public String getMeasurementRange(){return measurementRange;} public void setMeasurementRange(String v){measurementRange=v;}
 public String getUnit(){return unit;} public void setUnit(String v){unit=v;} public LocalDate getPurchaseDate(){return purchaseDate;} public void setPurchaseDate(LocalDate v){purchaseDate=v;}
 public String getLocation(){return location;} public void setLocation(String v){location=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public boolean isActive(){return active;} public void setActive(boolean v){active=v;} public AppUser getOwner(){return owner;} public void setOwner(AppUser v){owner=v;}
}
