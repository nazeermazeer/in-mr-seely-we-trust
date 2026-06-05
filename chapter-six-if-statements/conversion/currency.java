public class currency{
    int mydollars;
    String mycurrency;
    double conversionamount;
    String conversionmessage;
    public void setconversion(int dollars, String currency){
        mydollars = dollars;
        mycurrency = currency;
        
        if(mycurrency == "E"){
            conversionamount = mydollars * 0.7646;
        }
        else if(mycurrency == "J"){
            conversionamount = mydollars * 86.950;
        }
        else if(mycurrency == "C"){
            conversionamount = mydollars * 6.7760;
        }
        else if(mycurrency == "G"){
            conversionamount = mydollars * (1/1200);
        }
        else{
            conversionmessage = "You're Fired!";
        }
    }
    
    public String getconversion(){
        if(conversionmessage != "You're Fired!"){
            if (mycurrency == "E"){
                conversionmessage = conversionamount + " Euros";
            }
            if (mycurrency == "J"){
                conversionmessage = conversionamount + " Japenese Yen";
            }
            if (mycurrency == "C"){
                conversionmessage = conversionamount + " Chinese Yuan";
            }
            if (mycurrency == "G"){
                conversionmessage = conversionamount + " Ounces Of Gold";
            }
        }
        return conversionmessage;
    }
}