package extends1.access.parent;

public class Parent {
    public int publicValue;
    protected int protectedValue;
    int defaultValue;
    private int privateValue;


    protected void protectedMethod(){
        System.out.println("parent.protectedMethod");
    }
   void defaultMethod(){
        System.out.println("parent.defaultMethod");
    }
    private void privateMethod(){
        System.out.println("parent.publicMethod");
    }

    public void publicMethod(){
        System.out.println("===Parent 메서드 안===");
        System.out.println("publicValue" + publicValue);
        System.out.println("protectedValue" + protectedValue);
        System.out.println("defaultValue" + defaultValue);
        System.out.println("privateValue" + privateValue);

        //부모 메서드에서 호출 가능
        defaultMethod();
        privateMethod();
    }
}
