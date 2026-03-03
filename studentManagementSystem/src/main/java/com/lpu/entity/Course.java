package com.lpu.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Course {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private String trainer;
	@ManyToMany(mappedBy = "courses", cascade = {CascadeType.MERGE, CascadeType.PERSIST,CascadeType.REMOVE})
	private List<Student> students;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getTrainer() {
		return trainer;
	}
	public void setTrainer(String trainer) {
		this.trainer = trainer;
	}
	public List<Student> getStudents() {
		return students;
	}
	public void setStudents(List<Student> students) {
		this.students = students;
	}
	public Course() {
		super();
	}
	public Course(String name, String trainer) {
		super();
		this.name = name;
		this.trainer = trainer;
	}
	@Override
	public String toString() {
		return "Course [id=" + id + ", name=" + name + ", trainer=" + trainer + "]";
	}
	
	
}
