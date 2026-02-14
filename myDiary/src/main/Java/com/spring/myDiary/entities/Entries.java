package com.spring.myDiary.entities;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import org.springframework.format.annotation.DateTimeFormat;
@Entity
public class Entries {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private int id;
 @DateTimeFormat(pattern="yyyy-MM-dd")
private  Date entrydate;
 private  String description;
 private int userid;
 public int getId() {
	return id;
 }
 public Entries() {
	 
 }
 public void setId(int id) {
	this.id = id;
 }
 public Date getEntrydate() {
	return entrydate;
 }
 public void setEntrydate(Date entrydate) {
	this.entrydate = entrydate;
 }
 public String getDescription() {
	return this.description;
 }
 public void setDescription(String description) {
	this.description = description;
 }
 public Entries(int id, Date entrydate, String description) {
	super();
	this.id = id;
	this.entrydate = entrydate;
	this.description = description;
 }
 public int getUserid() {
	return userid;
 }
 public void setUserid(int userid) {
	this.userid = userid;
 }
 
}
