package gestor.anse.ar;

import java.io.Serializable;

//Date.java
public class Date implements Serializable{
 private static final long serialVersionUID = 1L;	

 private int day;
 private int month;
 private int year;

 // Constructor
 public Date(int day, int month, int year) {
     this.day = day;
     this.month = month;
     this.year = year;
 }

 // Getters and Setters
 public int getDay() {
     return day;
 }

 public void setDay(int day) {
     this.day = day;
 }

 public int getMonth() {
     return month;
 }

 public void setMonth(int month) {
     this.month = month;
 }

 public int getYear() {
     return year;
 }

 public void setYear(int year) {
     this.year = year;
 }

 // Display the date in dd/mm/yyyy format
 @Override
 public String toString() {
     return String.format("%02d/%02d/%04d", day, month, year);
 }

 // Basic validation method
 public boolean isValid() {
     if (day < 1 || day > 31) return false;
     if (month < 1 || month > 12) return false;
     if (year < 1) return false;
     return true;
 }
 public int compareTo(Date other) {
	    if (this.year != other.year) {
	        return Integer.compare(this.year, other.year);
	    }
	    if (this.month != other.month) {
	        return Integer.compare(this.month, other.month);
	    }
	    return Integer.compare(this.day, other.day);
	}
}