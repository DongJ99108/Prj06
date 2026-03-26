package ex01;

/*
num,name,kor,eng,mat
번호,이름,국어,영어,수학
1,사나,70,80,90
2,모모,0,70,100
3,쯔위,70,90,90
4,정연,80,90,70
5,원영,90,90,89
6,유진,100,100,100
*/
class Score {

	//입력:번호,이름,국어,영어,수학
         //num, name, kor, eng, mat
	//출력:번호 이름 국어 영어 수학 총점 평균, 등급
         //num, name, kor, eng, mat, tot, avg, grade
	// Field
	// 입력
	int    num;
	String name;
	int kor;
	int eng;
	int mat;
	
	
	// 출력
	int tot;
	double avg;
	char grade;
	
	// Constructor : 생성자
	// sts 에서 우클릭 - source - Generate Constructor using Field
	// 단축키 - alt + shift + s
	public Score(int num, String name, int kor, int eng, int mat) {
		this.num = num; // 일반적으로 전역변수와 지역변수의 이름이 같으면 오류가 나지만 전역변수 앞에 this.을 쓰면 얘기가 달라진다.
		this.name = name;
		this.kor = kor;
		this.eng = eng;
		this.mat = mat;

		//계산
		getTot();
		getAverage();
		getGrade();

	}
	
	private void getTot() { // return 문이 사라지자 int 를 void로 바꾸고 getTot(); 앞에 = 을 없앰
		this.tot = this.kor + this.eng + this.mat;
		
	}
	
	private void getAverage() {
		
		this.avg = (this.kor + this.eng + this.mat) / 3.0;
		
	}
	
	private void getGrade() {
		/*// 등급구하기
		char [] g = {'F', 'F', 'F', 'F', 'F', 'F', 'D', 'C', 'B', 'A', 'A'};
		
		this.grade = g[(int) avg / 10];
		*/
		int v = (int)this.avg / 10; // 정수와 정수의 계산은 무조건 결과값이 정수가 나온다.
		switch( v ) {
		case 10 : // 여기서 등급과 break 를 쓰지않는 이유는 case10 이나 case9 나 둘다 A 등급이기 때문에 평균이 100이라고 하더라도 case9로 자연스레 내려가 A 등급이 배정된다.
		case 9  : this.grade = 'A'; break;
		case 8  : this.grade = 'B'; break;
		case 7  : this.grade = 'C'; break;
		case 6  : this.grade = 'D'; break;
		default : this.grade = 'F'; break;
		}
		
	}


	static void title() { // static 은 이럴때 쓰는것 = 이걸 안쓰면 밑의 Score.title();에서 오류가 뜬다.
		String title = "번호 이름 국어 영어 수학 총점 평균   등급";
		System.out.println( title );
		
	}
	
	
	
	// Method
	void disp() {
		String fmt   = "%d    %s  %d   %d   %d   %d   %.2f %c\n";
        System.out.printf(fmt, num, name, kor, eng, mat, tot, avg, grade);
	}
}


class TestScore {

	public static void main(String[] args) {
		// Score sc1 = new Score(); // error : The constructor Score() is undefined 
		// 기본 생성자가 없고 다른 생성자만 존재할때 new Score(); 에러

		Score.title();
		
		Score sc1 = new Score(1,"사나",70,80,90);
		sc1.disp();
		Score sc2 = new Score(2,"모모",0,70,100);
		sc2.disp();
		Score sc3 = new Score(3,"쯔위",70,90,90);
		sc3.disp();
		Score sc4 = new Score(4,"정연",80,90,70);
		sc4.disp();
		Score sc5 = new Score(5,"원영",90,90,95);
		sc5.disp();
		Score sc6 = new Score(6,"유진",100,100,100);
		sc6.disp();
	}

}
