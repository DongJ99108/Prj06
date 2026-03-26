package tc01;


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

//입력:번호,이름,국어,영어,수학
//출력:번호 이름 국어 영어 수학 총점 평균
// 모든 Field 는 private 로
// 생성자에 게터세터 추가, toString 만들어서 작업

class Score {
	// Field
	private int    num;
	private String name;
	private int    kor;
	private int    eng;
	private int    mat;
	
	private int    tot;
	private double avg;
	private char   grade;
	
	// 생성자
	public Score() {} // sc2를 위해서
	public Score(int num, String name, int kor, int eng, int mat) {
		// super();
		this.num = num;
		this.name = name;
		this.kor = kor;
		this.eng = eng;
		this.mat = mat;
		
		this.tot = getTot();
		this.avg = getAvg();
		this.grade = getGrade();
	}
	public int getTot() {
		return kor + eng + mat;
	}
	public double getAvg() {
		return getTot() / 3.0;
	}
	
	public char getGrade() {
		char [] g = {'F', 'F', 'F', 'F', 'F', 'F', 'D', 'C', 'B', 'A', 'A'};
		
		this.grade = g[(int) avg / 10];
	}
	
	
	

	@Override
	public String toString() {
		return "Score [num=" + num + ", name=" + name + ", kor=" + kor + ", eng=" + eng + ", mat=" + mat + ", tot="
				+ tot + ", avg=" + avg + ", grade=" + grade + "]";
	}

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getKor() {
		return kor;
	}

	public void setKor(int kor) {
		this.kor = kor;
	}

	public int getEng() {
		return eng;
	}

	public void setEng(int eng) {
		this.eng = eng;
	}

	public int getMat() {
		return mat;
	}

	public void setMat(int mat) {
		this.mat = mat;
	}
	public void calc() {
		this.tot = getTot();
		this.avg = getAvg();
		this.grade = getGrade();
		
	}

// 총점, 평균, 등급은 게터세터 함수를 만들지않는다. - 다른 것과 차이는 외부에서 입력을 필요로 하냐 하지않느냐이다. 게터세터는 외부와 내부의 데이터 관리를 위한것인데 총점, 평균, 등급은 외부에서 입력하기보단 내부의 계산을 통해 나오는 것이기 때문
	
	
	
	
	
	
	
}
public class TeacherScore {

	public static void main(String[] args) {
		Score sc1 = new Score(1,"사나",70,80,85);
		System.out.println(sc1.toString());
		System.out.println("번호: " + sc1.getNum());
		System.out.println("이름: " + sc1.getName());
		System.out.println("총점: " + sc1.getTot());
		System.out.println("평균: " + sc1.getAvg());
		
		// Score sc2 = new Score(2,"모모",0,70,100);
		Score sc2 = new Score();
		sc2.setNum(2);
		sc2.setName("모모");
		sc2.setKor(0);
		sc2.setEng(70);
		sc2.setMat(100);
		sc2.calc(); // 새로만들어야함
		
		System.out.println( sc2 );
		sc2.title();
		sc2.disp();
		
		
		
		
		
		
	}

	}


