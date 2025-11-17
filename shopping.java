class Product{
    void show(){
        System.out.println("This is a product");
    }
}
class Electronics extends Product{
    @Override
    void show(){
        System.out.println("This is an electronic product");
    }
}
class Clothing extends Product{
    @Override
    void show(){
        System.out.println("This is a clothing product");
    }
}

public class shopping {
    public static void main(String[] args) {
        Product p1 = new Electronics();
        Product p2 = new Clothing();
        
        p1.show(); 
        p2.show(); 
    }
}
