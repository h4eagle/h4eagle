package lesson4;

public record BMI(double height, double weight) {
	public void  showBMI() {
		double height2 = height*0.01;
		double bmi = weight / (height2*height2);
		System.out.println("당신의 Bmi는 "+bmi+"입니다.");
	}
}
