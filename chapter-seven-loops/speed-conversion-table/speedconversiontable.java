public class speedconversiontable{
    int mystartkph, myendkph;
    double mileperhour;
    public void displaytable(int startkph, int endkph){
        mystartkph = startkph;
        myendkph = endkph;
        
        System.out.println("KPH           MPH");
        System.out.println("=================");
        for(int i = mystartkph; i <= myendkph; i+=10){
            mileperhour = i * 0.6214;
            
            System.out.println(i + "           " + mileperhour);
            
        }
    }
}