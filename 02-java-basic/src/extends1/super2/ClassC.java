package extends1.super2;

public class ClassC extends ClassB{

    public ClassC (){
        super(10,20); //생성자가 정의 되어있기 때문에 불가 기본생성자만 가능
        System.out.println("ClassC 생성자");
    }
}
