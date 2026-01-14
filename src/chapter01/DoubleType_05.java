package chapter01;

public class DoubleType_05 {

	public static void main(String[] args) {
		// 실수: float(4byte) -> double(8byte)

		float fNum = 3.14f; // 4byte
		double dNum = 3.14; // 8byte

		System.out.println(((Object)(dNum)).getClass().getName());
		System.out.println(((Object)(fNum)).getClass().getName());
		
		System.out.println(fNum);
		System.out.println(dNum);

	}

}
