package com.lpu.FewAnnotations;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Table(name = "book", uniqueConstraints = @UniqueConstraint(columnNames = "email"))
@Entity(name = "Book_1")
public class Book {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "book_name", unique = true, nullable = false)
	private String name;
	@Column(updatable = false)
	private String author;
	@CreationTimestamp
	private LocalDateTime created_datetime;
	@UpdateTimestamp
	private LocalDateTime updates_datetime;
	
	@Enumerated
	private BookType type;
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
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public LocalDateTime getCreated_datetime() {
		return created_datetime;
	}
	public void setCreated_datetime(LocalDateTime created_datetime) {
		this.created_datetime = created_datetime;
	}
	public LocalDateTime getUpdates_datetime() {
		return updates_datetime;
	}
	public void setUpdates_datetime(LocalDateTime updates_datetime) {
		this.updates_datetime = updates_datetime;
	}
	
	
	public BookType getType() {
		return type;
	}
	public void setType(BookType type) {
		this.type = type;
	}
	public Book() {
		super();
	}
	public Book(int id, String name, String author, LocalDateTime created_datetime, LocalDateTime updates_datetime,
			BookType type) {
		super();
		this.id = id;
		this.name = name;
		this.author = author;
		this.created_datetime = created_datetime;
		this.updates_datetime = updates_datetime;
		this.type = type;
	}
	
}
