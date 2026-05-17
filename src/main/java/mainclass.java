public class mainclass {

    private int yearofCreation;
     private String model;

     public mainclass(int year ,String model){
         this.yearofCreation=year;
            this.model=model;
     }
     public void display(){
         System.out.println("the year of creation is "+yearofCreation);
         System.out.println("the model is "+model);
     }


    public int getYearofCreation() {
        return yearofCreation;
    }

    public void setYearofCreation(int yearofCreation) {
        this.yearofCreation = yearofCreation;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }
}
