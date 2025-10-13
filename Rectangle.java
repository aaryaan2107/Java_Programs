class Rectangle{
    {
        System.out.println("Object initialized");
    }
    
    static int count;
    static {
        System.out.println("Static block initialized");
        count = 0;
    }

    float length, breadth ;

    Rectangle(float l, float b){
        this.length = l ;
        this.breadth = b ;
        count++;
    }

    Rectangle(){
        this.length = 0;
        this.breadth = 0;
        count++ ;
    }

    Rectangle( Rectangle obj ){
        this.length = obj.length ;
        this.breadth = obj.breadth ;
        count++;
    }

    public float area(){
        return length * breadth ;
    }

    void display(){
        System.out.println("Length : " + length + "\n Breadth : " + breadth + "\n Area : " + area() );
        System.out.println("Total objects as on now => " + count);
        System.out.println("===========================================");
    }

    public static void main(String[] args) {
        
        Rectangle r1 = new Rectangle(5, 6);
        Rectangle r2 = new Rectangle(3.4f,3.7f);
        Rectangle r3 = new Rectangle();
        Rectangle r4 = new Rectangle(r1);
        
        
        r1.display();
        r2.display();
        r3.display();
        r4.display();

    
    }

}