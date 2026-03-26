package ex04;


class Member {
	// Field 는 전부 private 이다 무조건!
	// access modifier(public, private, protected, package 를 안붙이면 package level 이다. 
	// package level 변수 : 같은 폴더에서 변수를 공유
	private int id;
	private String name;
	private String email;
	
	// Constructor
	public Member() {}
	
	public Member(int id, String name, String email) {
		this.id = id;
		this.name = name;
		this.email = email;
	}

	// toString
	@Override
	public String toString() {
		return "Member [id=" + id + ", name=" + name + ", email=" + email + "]";
	}
	
	// Setter 함수 : 외부 클래스에서 내부 Field 에 값을 넣는 방법
	
	// Getter 함수 : 내부 Field 에서 외부클래스에 값을 내보내는 방법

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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	// 알트 + 쉬프트 + s -> 게터세터

	
	
	
}

public class TestMember {

	public static void main(String[] args) {
		
		Member m1 = new Member();
		m1.setId(1);
		m1.setName("박찬호");
		m1.setEmail("chanho@mlb.com");
		System.out.println( m1 );
		
		String name1 = m1.getName();
		System.out.println( "m1의 이름:" + name1 );
		
			
		Member m2 = new Member(2, "강호동", "hodong@lg.com");
		System.out.println( m2 );
		// m2.email = "hodong@ssg.com"; // error : not visible(private 때문에)
		m2.setEmail("hodong@ssg.com");
		System.out.println( m2 );
		System.out.println("m2의 ID:" + m2.getId());
		System.out.println("m2의 이름:" + m2.getName());
		System.out.println("m2의 이메일:" + m2.getEmail());
	}

}
