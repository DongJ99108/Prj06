package ex05;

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
	public Score(int num, String name, int kor, int eng, int mat) {
		// super();
		this.num = num;
		this.name = name;
		this.kor = kor;
		this.eng = eng;
		this.mat = mat;
		
		setTot();
		setAvg();
		setGrade();
		
	}
	private void setTot() { // return 문이 사라지자 int 를 void로 바꾸고 getTot(); 앞에 = 을 없앰
		this.tot = this.kor + this.eng + this.mat;
		
	}
	private void setAvg() {
		this.avg = (this.kor + this.eng + this.mat) / 3.0;
	}
	private void setGrade() {
		char [] g = {'F', 'F', 'F', 'F', 'F', 'F', 'D', 'C', 'B', 'A', 'A'};
		
		this.grade = g[(int) avg / 10];
	}
	/*
	private void getTot1() {
		this.tot = this.kor + this.eng + this.mat;
	}
	
	
*/
	//toString
	
	@Override
	public String toString() {
		return "Score [num=" + num + ", name=" + name + ", kor=" + kor + ", eng=" + eng + ", mat=" + mat + ", tot="
				+ tot + ", avg=" + avg + ", grade=" + grade + "]";
	}
	/*
	 * @Override public String toString() { return "Score [num=" + num + ", name=" +
	 * name + ", kor=" + kor + ", eng=" + eng + ", mat=" + mat + "]"; }
	 */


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
	public int getTot() {
		return tot;
	}
	public void setTot(int tot) {
		this.tot = tot;
	}
	public double getAvg() {
		return avg;
	}
	public void setAvg(double avg) {
		this.avg = avg;
	}
	public char getGrade() {
		return grade;
	}
	public void setGrade(char grade) {
		this.grade = grade;
	}
	
	
	
	static void title() { // static 은 이럴때 쓰는것 = 이걸 안쓰면 밑의 Score.title();에서 오류가 뜬다.
		String title = "번호 이름 국어 영어 수학 총점   평균   등급";
		System.out.println( title );
		
	}
	
	
	// Method
	void disp() {
	String fmt          = "%d   %s    %d   %d   %d   %d   %.2f  %c\n";
	System.out.printf(fmt, num, name, kor, eng, mat, tot, avg, grade);
	}
	
	
	
	
	
	
}

public class TestScore {

	public static void main(String[] args) {
		
		Score.title();
		
		Score s1 = new Score(1,"사나",70,80,85);
		s1.disp();
		Score s2 = new Score(2,"모모",0,70,100);
		s2.disp();
		Score s3 = new Score(3,"쯔위",70,90,90);
		s3.disp();
		Score s4 = new Score(4,"정연",80,90,70);
		s4.disp();
		Score s5 = new Score(5,"원영",90,90,95);
		s5.disp();
		Score s6 = new Score(6,"유진",100,100,100);
		s6.disp();

		
		
		
		
		
	} // class TestScore

} // main



















