package poly.basic;

public class CastingMain4 {

    public static void main(String[] args) {
        Parent parent1 = new Child();
        Child child1 = (Child) parent1;
        child1.childMethod(); // 문제 없음

        Parent parent2 = new Parent();
        Child child2 = (Child) parent2; // 런타임 오류 ClassCastException
        // ClassCastException = 클래스 캐스팅을 잘못환 경우(인스턴스에 존재하지 않는 것으로 다운 캐스팅 하는경우)
        child2.childMethod();  // 실행 불가
    }
}
