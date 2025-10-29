class animal{
    int power;
    String properties;

   //setters and getters of power
    public void setPower(int power){
        this.power=power;
    }
    public int getPower(){
        return power;
    }
    //setters and getters of properties
    public void setProperties(String properties){
        this.properties=properties;
    }
    public String getProperties(){
        return properties;
    }

}
//introducing the extended subclass which contains the information of the parent class
class dog extends animal{
    float bitepi;
    String colour;
    //setters and getters of bitepi

    public float getBitepi() {
        return bitepi;
    }

    public void setBitepi(float bitepi) {
        this.bitepi = bitepi;
    }


    //setters and getters of colour
    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }
}

public class Main {
    public static void main(String[] args) {
        //introduction to inheritance in java
        //making the object of the base class which is animal
       // animal a= new animal();
       // a.setPower(5800);
       // System.out.println(a.getPower());
       // a.setProperties("i am the powerful animal darling");
       // System.out.println(a.getProperties());


        //introducing the new object which is the extended object from the parent class by which we can access oject from parent class
        dog d = new dog();
        d.setPower(5800);
        System.out.println(d.getPower());
        d.setProperties("i am the powerful animal darling");
        System.out.println(d.getProperties());
        d.setBitepi(2500);
        System.out.println(d.getBitepi());
        d.setColour("im black in colour");
        System.out.println(d.getColour());
    }
}