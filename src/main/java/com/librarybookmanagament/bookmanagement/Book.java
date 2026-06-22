package com.librarybookmanagament.bookmanagement;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Book {
@Id
int id;
String title;
String author;
String category;
int price;
int availabelcopies;

public Book() {
	super();
	// TODO Auto-generated constructor stub
}

public Book(int id, String title, String author, String category, int price, int availabelcopies) {
	super();
	this.id = id;
	this.title = title;
	this.author = author;
	this.category = category;
	this.price = price;
	this.availabelcopies = availabelcopies;
}

public int getId() {
	return id;
}

public void setId(int id) {
	this.id = id;
}

public String getTitle() {
	return title;
}

public void setTitle(String title) {
	this.title = title;
}

public String getAuthor() {
	return author;
}

public void setAuthor(String author) {
	this.author = author;
}

public String getCategory() {
	return category;
}

public void setCategory(String category) {
	this.category = category;
}

public int getPrice() {
	return price;
}

public void setPrice(int price) {
	this.price = price;
}

public int getAvailabelcopies() {
	return availabelcopies;
}

public void setAvailabelcopies(int availabelcopies) {
	this.availabelcopies = availabelcopies;
}

@Override
public String toString() {
	return "Book [id=" + id + ", title=" + title + ", author=" + author + ", category=" + category + ", price=" + price
			+ ", availabelcopies=" + availabelcopies + "]";
}


}
