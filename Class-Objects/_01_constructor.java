class Cylinder{
    private float radius;
    private float height;

    //Constructor 
    public Cylinder(){
        radius = 0.0f;
        height = 0.0f;
    }
    public Cylinder(int r,int h){
        this.radius = r;
        this.height = h;
    }
    public void setter(int r,int h){
        this.radius = r;
        this.height = h;
    }
    public float volume(){
        return 3.14f*radius*radius*height;
    }
    public float surfaceArea(){
        return 3.14f*2*radius*height;
    }
}
//Main block
public class _01_constructor {
    public static void main(String[]args){
        Cylinder obj = new Cylinder(1,1);
        System.out.println("Volume : "+obj.volume());
        System.out.println("Surface Area : "+obj.surfaceArea());
    }
}
