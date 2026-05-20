package gettersetter.in;

public class Car {
    private  String color;
    private String model;
    private int cost;

    public Car(String color,String model,int cost){
        this.color=color;
        this.model=model;
        this.cost=cost;
    }
    public String getColor(){
        return color;
    }
     void setColor(String color) {
         if (color.equals("yellow")) {
             System.out.println("tatti color");
         } else {
             this.color = color;
         }
     }
    public String getModel(){
        return model;

    }
}
