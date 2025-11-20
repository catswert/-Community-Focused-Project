import java.util.ArrayList;
class videoGameLib
{
    private int numOfGames;
    private String accountName;
    private double balance;
    private ArrayList<videoGame> ownedGamesList;
    private String ownedGameNameList;
    private ArrayList<videoGame> storeGamesList;
    private String storeGameNameList;
    private videoGame gameA=new videoGame("game1",5.50,"Visual Novel",1.0);//Games automatically in the "store"
    private videoGame gameB=new videoGame("game2",3.99,"Shooter",4.0);
    //constructor
    public videoGameLib(String name)
    {
        accountName=name;
        balance=0.0;
        numOfGames=0;
        ownedGamesList =new ArrayList<>();
        storeGamesList =new ArrayList<>();
        storeGamesList.add(gameA);
        storeGamesList.add(gameB);
        ownedGameNameList = "Owned games: ";
        storeGameNameList = gameA.getName()+", "+gameB.getName()+", ";
    }
    //Prints out account name, balance, and number of games
    public void print(){
        System.out.println(accountName+": Balance="+balance+", number of games="+numOfGames);
    }
    /*accessors*/
    //Account name
    public String getAccountName(){
        return accountName;
    }
    //Number of games
    public int getNumOfGames(){
        return numOfGames;
    }
    //Balance
    public double getBalance(){
        return balance;
    }
    //The array list of owned games
    public ArrayList<videoGame> getOwnedGamesList(){
        return ownedGamesList;
    }
    public String getOwnedGamesNames(){
        return ownedGameNameList;
    }
    //The array list of games in the store
    public ArrayList<videoGame> getStoreGamesList(){
        return storeGamesList;
    }
    public String getStoreGamesNames(){
        return storeGameNameList;
    }
   
   
    /*Mutators*/
    //sets the account name
    public void setAccountName(String name){
        accountName=name;
    }
    //sets balance
    public void setBalance(double bal){
        balance=bal;
    }
    //sets the number of games
    public void setNumOfGames(int num){
        numOfGames=num;
    }




    /*other*/
    //returns the library as a string
    public String toString(){
        return accountName+":   \nbalance: $"+balance+"    \nGames("+numOfGames+"): "+ownedGamesList;
    }
    //Adds a game to the library, removes it from the store
    public String buy(videoGame game){
        if(!storeGamesList.contains(game))return("Game doesn't exist in the store.");
        else if(!(balance>=game.getPrice()))return("Insufficient funds.");
        else if(ownedGamesList.contains(game))return("Game already in the library.");
        else{
            balance-=game.getPrice();
            balance=Math.round(balance * 100.0) / 100.0;
            numOfGames++;




            ownedGamesList.add(game);
            ownedGameNameList+=game.getName()+", ";
            storeGamesList.remove(game);
            storeGameNameList=storeGameNameList.replace((game.getName()+", "),"");
            return"You bought "+game.getName()+".";
        }
    }
    //Removes a game from the library, adds it back to the store
    public String delete(videoGame game){
        if(!ownedGamesList.contains(game))return("Game not found");
        else{
            numOfGames--;
            ownedGamesList.remove(game);
            ownedGameNameList.replace((game.getName()+", "),"");
            storeGamesList.add(game);
            storeGameNameList+=game.getName()+", ";
            return "Deleted "+game.getName();
        }
    }
    //adds a game to the store
    public void publishGame(videoGame game){
        storeGameNameList+=game.getName()+", ";
        storeGamesList.add(game);
    }
   
    /*print methods*/
    //prints out the list of owned games
    //Can print out only names or all of their parameters
    public void printOwnedGames(boolean includeInfo){
        if(!includeInfo) System.out.println(ownedGameNameList);
        else{
            String info="";
            for(int i=0;i<ownedGamesList.size();i++){
                info+=ownedGamesList.get(i)+"\n";
            }
            System.out.println(info);
        }
    }
    //prints out the list of games in the store
    //Can print out only names or all of their parameters
    public void printStoreGames(boolean includeInfo){
        if(!includeInfo) System.out.println("Available games: "+storeGameNameList);
        else{
            String info="";
            for(int i=0;i<storeGamesList.size();i++){
                info+=storeGamesList.get(i)+"\n";
            }
            System.out.println("Available games:\n"+info);
        }
    }  
}


