class SmartDevice{
    private String brand;
    private boolean isPowerOn;

    public SmartDevice(String b){
        this.brand=b;
        this.isPowerOn=false;
    }

    public void turnOn(){
        isPowerOn=true;
    }
    public void turnOff(){
        isPowerOn=false;
    }

    public String getBrand() {
        return brand;
    }

    public boolean isPowerOn() {
        return isPowerOn;
    }

    public void status(){
        if(isPowerOn){
            System.out.print(brand+" is ON");
        }else{
            System.out.print(brand+" is OFF");
        }
    }
}
class Hub<T>{
    private T device;

    public void storeDevice(T item){
        this.device=item;
    }
    public T getDevice(){
        return device;
    }
    public  String statusReport(){
        return device.toString();
    }
}

public class p2 {
    public static void main(String[] args){
        SmartDevice phone=new SmartDevice("iphone");
        Hub<SmartDevice> hub=new Hub<>();
        hub.storeDevice(phone);
        phone.turnOn();
        phone.status();
    }
}
