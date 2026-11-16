package access.b;

import access.a.PublicClass;

public class PublicClassOuterMain {
    public static void main(String[] args) {
        PublicClass publicClass = new PublicClass();
        
        // defaul로 선언되었기때문에 다른 패키지에서 사용 불가
        //DefaultClass1 defaultClass1 = new DefaultClass1();
        //DefaultClass2 defaultClass2 = new DefaultClass2();
    }
}
