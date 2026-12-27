class Solution{
    public String trafficSignal(int timer){
        boolean green=timer==0;
        boolean orange=timer==30;
        boolean red=timer>30&&timer<=90;
        if(green)return "Green";
        if(orange)return "Orange";
        if(red)return "Red";
        return "Invalid";
    }
}