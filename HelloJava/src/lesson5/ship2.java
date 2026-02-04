package lesson5;

public interface ship2 {
	//int move();
	//int carry();

	
	//default > 구현하는 객체를 통해 사용해야 가능
	//static > 인터페이스 그 자체로 호출해야가능
	default int move() {
		return 4;
	}

	static int carry() {
		return 2;
	}

}
