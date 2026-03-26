package ex03;

class Member {
	// Field - 전역변수
	int id;
	String name;
	String email;
	
	// Constructor - 생성자
	public Member() {}// 기본 생성자

	public Member(String msg) { 
		System.out.println(msg + "객체 생성");
	}
	
	public Member(int id, String name, String email) {
		this("msg");     // 기본생성자 Member() 를 호출시켰음(위에있는거) this : 나 자신
		// super(); // super : 부모 클래스 -> parent, super() : 부모 클래스의 기본 생성자를 호출한다는 뜻
		this.id = id;
		this.name = name;
		this.email = email;
	}
	
	//override methods
	@Override
	public String toString() { // toString 했을때 값을 정확하게 알 수 있음
		return "Member [id=" + id + ", name=" + name + ", email=" + email + "]";
	}
	
}

class TestMember {

	public static void main(String[] args) {
		Member m1 = new Member();
		m1.id = 1;
		m1.name = "박찬호";
		m1.email = "chanho@mlb.com";
		System.out.println( m1 );
		
		Member m2 = new Member(2, "강호동", "hodong@lg.com");
		System.out.println( m2 );

	}

}











