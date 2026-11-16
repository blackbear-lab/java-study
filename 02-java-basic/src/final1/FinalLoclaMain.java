package final1;

public class FinalLoclaMain {

    public static void main(String[] args) {
        final int data1;
        //final은 최초한번만 값을 할당 가능
        data1 = 10;
//        data1 = 20;

        final int data2 = 10;
        //data2 = 20;
    }

    static void method(final int parameter) {
        //메소드에서 인수로 사용되는 경우 한번만 사용
        //parameter = 20; 컴파일 에러 발생
    }
}
