package com.pcas.app;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
/** Appointment entity. */
public class Appointment {
 private int id,petId; private String vetName,reason,status; private LocalDateTime dateTime;
 public Appointment(int id,int petId,LocalDateTime dateTime,String vetName,String reason,String status){setId(id);setPetId(petId);setDateTime(dateTime);setVetName(vetName);setReason(reason);setStatus(status);}
 public Appointment(int petId,LocalDateTime dt,String vet,String reason){this(0,petId,dt,vet,reason,"Scheduled");}
 public int getId(){return id;} public void setId(int v){if(v<0)throw new IllegalArgumentException("Invalid ID");id=v;}
 public int getPetId(){return petId;} public void setPetId(int v){if(v<=0)throw new IllegalArgumentException("Select a valid pet");petId=v;}
 public LocalDateTime getDateTime(){return dateTime;} public void setDateTime(LocalDateTime v){if(v==null)throw new IllegalArgumentException("Date and time required");dateTime=v;}
 public String getVetName(){return vetName;} public void setVetName(String v){vetName=req(v,"Veterinarian");}
 public String getReason(){return reason;} public void setReason(String v){reason=req(v,"Appointment reason");}
 public String getStatus(){return status;} public void setStatus(String v){if(!java.util.List.of("Scheduled","Completed","Cancelled").contains(v))throw new IllegalArgumentException("Invalid status");status=v;}
 private String req(String s,String n){if(s==null||s.isBlank())throw new IllegalArgumentException(n+" is required");return s.trim();}
 public String toCsv(){return id+","+petId+","+dateTime+","+clean(vetName)+","+clean(reason)+","+status;}
 public static Appointment fromCsv(String s){String[]p=s.split(",",6);if(p.length!=6)throw new IllegalArgumentException("Bad appointment row");return new Appointment(Integer.parseInt(p[0]),Integer.parseInt(p[1]),LocalDateTime.parse(p[2]),p[3],p[4],p[5]);}
 private String clean(String s){return s.replace(","," ");}
 public String displayDate(){return dateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));}
}