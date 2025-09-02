package iuh.cntt.khmt;
import java.util.Objects;
/**
 * @description:  Course.java
 * @author:       Lê Phạm Gia Long - 24657011
 * @version:      1.0
 * @created:      2 thg 9, 2025 09:05:36
 */

public class Course {
	private String id;
	private String title;
	private int credit;
	private String department;
	
	public Course(String id, String title, int credit, String department) {
		setId(id);
		setTitle(title);
		setCredit(credit);
		setDepartment(department);
	}
	
	public String getId() { return id; }
	public String getTitle() { return title; }
	public int getCredit() { return credit; }
	public String getDepartment() { return department; }
	
	
	public final void setId(String id) {
		if (id == null || id.trim().length() < 3) {
		throw new IllegalArgumentException("ID must have at least 3 characters");
		}
		String trimmed = id.trim();
		if (!trimmed.matches("[A-Za-z0-9]+")) {
		throw new IllegalArgumentException("ID must contain only letters or digits");
		}
		this.id = trimmed;
	}
	
	public final void setTitle(String title) {
		if (title == null || title.trim().isEmpty()) {
			throw new IllegalArgumentException("Title must not be empty");
		}
		this.title = title.trim();
	}
	
	public final void setCredit(int credit) {
		if (credit <= 0) {
			throw new IllegalArgumentException("Credit must be greater than 0");
		}
		this.credit = credit;
	}
	
	public final void setDepartment(String department) {
		this.department = department == null ? "" : department.trim();
	}
	
	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof Course)) return false;
		Course course = (Course) o;
		return id.equalsIgnoreCase(course.id);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(id.toLowerCase());
	}
	
	@Override
	public String toString() {
		return String.format("%-10s | %-30s | %5d | %-20s", id, title, credit, department);
	}
}

