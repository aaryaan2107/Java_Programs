public class Access {
    
    static int count = 0;
    String firstName, lastName; 

    void update(){
        this.count++;
    }

    void display(){
        System.out.println("First name : "+ firstName);
        System.out.println("Last name : "+ lastName);

    }

    Access(String fname, String lname){
        this.firstName = fname;
        this.lastName = lname;
    }

    public static void main(String[] args){

        Access s1 = new Access("Nikita", "Jeswani");

        s1.display();
        System.out.println("Value of count :" + count);

        s1.update();
        System.out.println("Value of count :" + count);
    }

    
}
