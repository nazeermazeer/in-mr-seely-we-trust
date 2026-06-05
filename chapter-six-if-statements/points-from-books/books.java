public class books {
    int mybooks, points;
    public void setpoints(int books){
        mybooks = books;
        if(mybooks == 0){
            points = 0;
        }
        else if(mybooks == 1){
            points = 5;
        }
        else if(mybooks == 2){
            points = 15;
        }
        else if(mybooks == 3){
            points = 30;
        }
        else{
            points = 60;
        }
    }
    public int getpoints(){
        return points;
    }
}