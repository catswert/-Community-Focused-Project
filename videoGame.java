class videoGame
{
    private String name;
    private double price;
    private double tempPrice;
    private String genre;
    private boolean sale;
    private boolean newRelease;
    private double rating;
    /*Constructors*/
    //takes name, price, genre, and rating
    public videoGame(String name,double price,String genre,double rating)
    {
        this.name=name;
        this.price=price;
        this.genre=genre;
        sale=false;
        newRelease=false;
        this.rating=rating;
    }
    //takes name, price, and genre
    public videoGame(String name,double price,String genre)
    {
        this.name=name;
        this.price=price;
        this.genre=genre;
        sale=false;
        newRelease=false;
        rating=0.0;
    }
    //takes name and price
    public videoGame(String name,double price)
    {
        this.name=name;
        this.price=price;
        genre="N/A";
        sale=false;
        newRelease=false;
        rating=0.0;
    }
    /*Accessors*/
    public String getName(){
        return name;
    }
    public double getPrice(){
        if(!sale)return price;
        else return tempPrice;
    }
    public String getGenre(){
        return genre;
    }
    public boolean isOnSale(){
        return sale;
    }
      public boolean getNewRelease(){
        return newRelease;
    }
    public double rating(){
        return rating;
    }
    /*mutators*/
    public void setName(String name){
        this.name=name;
    }
    public void setPrice(double price){
        this.price=price;
    }
    public void setGenre(String genre){
        this.genre=genre;
    }
    //if the sale is set, a temporary reduced price is set.
    public void setSale(int discount){
        sale=true;
        tempPrice=price*((double)discount/100);
    }
    public void stopSale(){
        sale=false;
    }
    public void setRating(double rating){
        this.rating=rating;
    }
    public void setNewRelease(boolean newRelease){
        this.newRelease=newRelease;
    }




    //Converts the videogame into a string.
    public String toString(){
        return "\""+name+"\" ("+genre+") "+rating+"/10";
    }
   
   
}





