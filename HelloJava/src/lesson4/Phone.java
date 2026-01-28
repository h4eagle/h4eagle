package lesson4;

public record Phone(String name,int value,int month, double fee) {
	public void calculation() {
		double result = (value / month)+(value*fee/100)/12;
		System.out.println("매월 할부금은 : " + result);
	}
}
