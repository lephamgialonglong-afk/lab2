package iuh.cntt.khmt;
import java.util.*;
/**
 * @description:  CourseList.java
 * @author:       Lê Phạm Gia Long - 24657011
 * @version:      1.0
 * @created:      2 thg 9, 2025 09:07:07
 */

public class CourseList {
	private Course[] items;
	private int size;
	
	public CourseList(int capacity) {
		if (capacity <= 0) {
			throw new IllegalArgumentException("Length of the array must be greater than 0");
		}
		this.items = new Course[capacity];
		this.size = 0;
	}
	
	public int size() { return size; }
	
	private void ensureCapacity(int minCapacity) {
		if (minCapacity <= items.length) return;
		int newCap = Math.max(items.length * 2, minCapacity);
		items = Arrays.copyOf(items, newCap);
	}
	
	public void add(Course c) {
		if (c == null) throw new IllegalArgumentException("Course is null");
		if (findById(c.getId()) != null) {
			throw new IllegalArgumentException("Course ID already exists");
		}
		ensureCapacity(size + 1);
		items[size++] = c;
	}
	public List<Course> getAll() {
		List<Course> list = new ArrayList<>(size);
		for (int i = 0; i < size; i++) list.add(items[i]);
		return list;
	}
	
	
	public void removeById(String id) {
		int idx = indexOfId(id);
		if (idx < 0) throw new IllegalArgumentException("Course ID not found");
		for (int i = idx + 1; i < size; i++) items[i - 1] = items[i];
		items[--size] = null;
	}
	
	
	private int indexOfId(String id) {
		if (id == null) return -1;
		for (int i = 0; i < size; i++) {
			if (items[i].getId().equalsIgnoreCase(id)) return i;
		}
		return -1;
	}
	
	
	public Course findById(String id) {
		int idx = indexOfId(id);
		return idx >= 0 ? items[idx] : null;
	}
	public List<Course> findByTitleContains(String keyword) {
		if (keyword == null) return null;
		String kw = keyword.trim().toLowerCase();
		List<Course> rs = new ArrayList<>();
		for (int i = 0; i < size; i++) {
			if (items[i].getTitle().toLowerCase().contains(kw)) rs.add(items[i]);
		}
		return rs.isEmpty() ? null : rs;
	}
	
	
	public List<Course> findByDepartment(String dept) {
		if (dept == null) return null;
		String d = dept.trim().toLowerCase();
		List<Course> rs = new ArrayList<>();
		for (int i = 0; i < size; i++) {
			if (items[i].getDepartment().toLowerCase().equals(d)) rs.add(items[i]);
		}
		return rs.isEmpty() ? null : rs;
	}
	
	
	public List<Course> sortByTitle() {
		List<Course> copy = getAll();
		copy.sort(Comparator.comparing(Course::getTitle, String.CASE_INSENSITIVE_ORDER));
		return copy;
		}
		public List<Course> findMaxCreditCourses() {
		if (size == 0) return Collections.emptyList();
		int max = items[0].getCredit();
		for (int i = 1; i < size; i++) max = Math.max(max, items[i].getCredit());
		List<Course> rs = new ArrayList<>();
		for (int i = 0; i < size; i++) if (items[i].getCredit() == max) rs.add(items[i]);
		return rs;
	}
	
	
	public String findTopDepartment() {
		if (size == 0) return null;
		Map<String, Integer> cnt = new HashMap<>();
		for (int i = 0; i < size; i++) {
			String d = items[i].getDepartment();
			cnt.put(d, cnt.getOrDefault(d, 0) + 1);
		}
		String best = null; int bestN = -1;
		for (Map.Entry<String, Integer> e : cnt.entrySet()) {
			if (e.getValue() > bestN) { bestN = e.getValue(); best = e.getKey(); }
		}
		return best;
	}
	public static String header() {
		return String.format("%-10s | %-30s | %5s | %-20s", "ID", "Title", "Cred", "Department");
	}
}