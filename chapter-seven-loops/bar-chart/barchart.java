public class barchart{
    int mysales1, mysales2, mysales3, mysales4, mysales5;
    double totstars = 0;
    String numstars = "";
    public void displaynumstars(int sales1, int sales2, int sales3, int sales4, int sales5){
        mysales1 = sales1;
        mysales2 = sales2;
        mysales3 = sales3;
        mysales4 = sales4;
        mysales5 = sales5;
        
        totstars = mysales1 / 100;
        for(int i = 0; i < totstars; i++){
            numstars += "*";
        }
        System.out.println("Store 1: " + numstars);
        
        totstars = mysales2 / 100;
        numstars = "";
        
        for(int i = 0; i < totstars; i++){
            numstars += "*";
        }
        System.out.println("Store 2: " + numstars);
        
        totstars = mysales3 / 100;
        for(int i = 0; i < totstars; i++){
            numstars += "*";
        }
        System.out.println("Store 3: " + numstars);
        
        totstars = mysales4 / 100;
        numstars = "";
        
        for(int i = 0; i < totstars; i++){
            numstars += "*";
        }
        System.out.println("Store 4: " + numstars);
        
        totstars = mysales5 / 100;
        numstars = "";
        
        for(int i = 0; i < totstars; i++){
            numstars += "*";
        }
        System.out.println("Store 5: " + numstars);
        
        
        
    }
}