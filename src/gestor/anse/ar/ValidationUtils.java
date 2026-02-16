package gestor.anse.ar;

//ValidationUtils.java
public class ValidationUtils {

 public static void validateName(String name) {
     if (name == null || name.trim().isEmpty()) {
         throw new IllegalArgumentException("Name cannot be empty.");
     }
     if (name.length() < 3) {
         throw new IllegalArgumentException("Name must have at least 3 characters.");
     }
 }

 public static void validateDescription(String description) {
     if (description == null || description.trim().isEmpty()) {
         throw new IllegalArgumentException("Description cannot be empty.");
     }
     if (description.length() < 5) {
         throw new IllegalArgumentException("Description must have at least 5 characters.");
     }
 }

 public static void validateDate(Date date) {
     if (date == null) {
         throw new IllegalArgumentException("Date cannot be null.");
     }
     if (!date.isValid()) {
         throw new IllegalArgumentException("Invalid date provided.");
     }
 }
}
