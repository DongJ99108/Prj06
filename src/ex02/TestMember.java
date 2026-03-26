package ex02;

import java.util.Objects;

class Member{
	
	// Field
	int    id;
	String name;
	
	// Constructor
	// 기본 생성자
	public Member() {}
	// 인자있는 생성자
	public Member(int id, String name) {
		this.id   = id;
		this.name = name;
	}

	// Method
	void disp() {
		System.out.println(id + " " + name );
	}
	@Override
	public int hashCode() {
		return Objects.hash(id, name);
	}
	// Object 의 equals() 를 재정의
	@Override
	public boolean equals(Object obj) { // 모든 객체의 부모는 object
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Member other = (Member) obj;
		return id == other.id && Objects.equals(name, other.name);
	}
	@Override
	public String toString() {
		return "Member [id=" + id + ", name=" + name + "]";
	}
	
	
	
	// method
	// @Override - annotation(이런 골뱅이로 시작하는것을 부르는 단어) -> 컴파일러에게 알려주는 기능
	
	/*
	// 내가 새로 만든 equals() <- Object 를 재정의한 것이 아니다
	@Override 를 사용하면 error 발생
	boolean equals(Member m3) {
		boolean result = false;
		
		if(this.id == m3.id) {
			if(this.name.equals(m3.name)) {
				result = true;
			} else {
				result = false;
			}
		} else {
			result = false;
		} // 기본값이 false 로 설정되어 있기 때문에 굳이 false 는 적지 않아도 ㄱㅊ
		
		return result;
	}
	*/
	
	
}

class TestMember {

	public static void main(String[] args) {
		Member m1 = new Member();
		m1.id     = 1;
		m1.name   = "단종";
		m1.disp();
		System.out.println(m1);            // ex02.Member@18b4aac2 - m1 과 m1.toString 은 같다이
		System.out.println(m1.toString()); // ex02.Member@18b4aac2 - 18b4aac2 : stack 에 있는 메모리 주소
		
		Member m2 = new Member(2, "엄홍도");
		m2.disp();
		System.out.println(m2);            // ex02.Member@764c12b6
		System.out.println(m2.toString()); // ex02.Member@764c12b6 - 764c12b6 : stack 에 있는 메모리 주소
		
		System.out.println( m1 == m2 ); // false
		
		Member m3 = new Member(1, "단종");
		System.out.println(m3);            // ex02.Member@c387f44 - c387f44 : stack 에 있는 메모리 주소
		// 객체를 주소로 비교
		System.out.println( m1 == m3 ); // false

		
		// 객체를 비교하여 주소가 아니라 내용을 비교 : equals
		// m1.equals(m3) 는 주소비교 이다. -> 내용비교를 위해서는 기능을 수정해야함
		System.out.println(m1.equals(m3)); // false
	}

}





















