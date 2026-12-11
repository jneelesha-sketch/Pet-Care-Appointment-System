package com.pcas.app;
/** Pet entity with encapsulated fields. */
public class Pet {
 private int id; private String name, species, breed, ownerName, ownerPhone;
 public Pet(int id,String name,String species,String breed,String ownerName,String ownerPhone){setId(id);setName(name);setSpecies(species);setBreed(breed);setOwnerName(ownerName);setOwnerPhone(ownerPhone);}
 public Pet(String name,String species,String breed,String ownerName,String ownerPhone){this(0,name,species,breed,ownerName,ownerPhone);}
 public int getId(){return id;} public void setId(int v){if(v<0)throw new IllegalArgumentException("Invalid pet ID");id=v;}
 public String getName(){return name;} public void setName(String v){name=required(v,"Pet name");}
 public String getSpecies(){return species;} public void setSpecies(String v){species=required(v,"Species");}
 public String getBreed(){return breed;} public void setBreed(String v){breed=required(v,"Breed");}
 public String getOwnerName(){return ownerName;} public void setOwnerName(String v){ownerName=required(v,"Owner name");}
 public String getOwnerPhone(){return ownerPhone;} public void setOwnerPhone(String v){String p=required(v,"Phone");if(!p.matches("[0-9+() -]{7,16}"))throw new IllegalArgumentException("Enter a valid phone number");ownerPhone=p;}
 private String required(String s,String label){if(s==null||s.isBlank())throw new IllegalArgumentException(label+" is required");return s.trim();}
 public String toCsv(){return id+","+clean(name)+","+clean(species)+","+clean(breed)+","+clean(ownerName)+","+clean(ownerPhone);}
 public static Pet fromCsv(String s){String[]p=s.split(",",6);if(p.length!=6)throw new IllegalArgumentException("Bad pet row");return new Pet(Integer.parseInt(p[0]),p[1],p[2],p[3],p[4],p[5]);}
 private String clean(String s){return s.replace(","," ");}
}