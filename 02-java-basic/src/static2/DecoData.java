package static2;

public class DecoData {

    //static메소드는 인스턴스 변수(instanceValue)및 인스턴스 메소드(instanceMethod())사용불가
    private int instanceValue;
    private static int staticValue;

    public static void staticCall() {
        //instanceValue++; //인스턴스 변수 접근, 컴파일 에러발생
        //instanceMethod(); //인스턴스 변수 접근, 컴파일 에러발생

        staticValue++;  //정적 변수
        staticMethod(); //정적 메소드
    }

    public static void staticCall(DecoData data) {
        data.instanceValue++;
        data.instanceCall();
    }

    public void instanceCall() {
        instanceValue++; //인스턴스 변수 접근, 컴파일 에러발생
        instanceMethod(); //인스턴스 변수 접근, 컴파일 에러발생

        staticValue++;  //정적 변수
        staticMethod(); //정적 메소드
    }

    private void instanceMethod() {
        System.out.println("instanceValue=" + instanceValue);
    }

    private static void staticMethod() {
        System.out.println("staticValue=" + staticValue);
    }
}
