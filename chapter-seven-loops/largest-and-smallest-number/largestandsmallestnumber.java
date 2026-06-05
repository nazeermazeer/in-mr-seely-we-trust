public class largestandsmallestnumber{
    int mynumber=0, largest=0, smallest=0, count=0;
    
    public void setlargestandsmallest(int number){
        mynumber = number;
        
        if(count==0){
            largest = mynumber;
            smallest = mynumber;
            count++;
        }
        if(mynumber > largest){
            largest = mynumber;
        }
        if(mynumber < smallest){
            smallest = mynumber;
        }
    }
    
    public int getlargest(){
        return largest;
    }
    
    public int getsmallest(){
        return smallest;
    }
}