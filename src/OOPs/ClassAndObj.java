package OOPs;
class Box{
    int length;
    int width;
    int height;
    Box(){

    }
    Box(int length,int width, int height){
        this.length=length;
        this.width=width;
        this.height=height;
    }

    Box(int side){
        this.length=side;
        this.width=side;
        this.height=side;
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("This is destroyed");
    }
    //    public static int area(){
//        return
//    }
}
public class ClassAndObj {
    public static void main(String[] args) {
        Box b1 = new Box(4);
        //new keyword dynamically Allocate the memory and return the refence to it.
        //constructor() is a special type of Function, which defined How the Object Should be initialized.
        System.out.println(b1.height);
        for(int i=0;i<100000000;i++){
            Box b = new Box(i);
        }
    }
}
