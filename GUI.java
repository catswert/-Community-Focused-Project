import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;




// GUI Input Form for your class
// Fork this repl
// Copy your class into MyClass.java
// Add JLabels and JTextfields for your class attributes
// Uncomment code in actionPerformed() to write to a file and change the constructor call for your class.








public class GUI {
 
  public static void main(String[] args) {

    videoGameLib library = new videoGameLib("");
    double balance=0.0;


    // A JFrame is a window where we can design our UI
    JFrame frame = new JFrame("Input Form");
    frame.setSize(1400, 700);
    // in FlowLayout, objects will be added in order
    frame.setLayout(new FlowLayout(FlowLayout.LEFT));


    // create Labels, TextFields, Buttons
    JButton createAccountButton = new JButton("Create Account");
    JLabel accountLabel = new JLabel();
    JLabel nameLabel = new JLabel("Enter account name");
    JTextField nameField = new JTextField(10);

    JLabel balanceLabel = new JLabel("Add money to the balance");
    JTextField balanceField = new JTextField(10);
    JButton balanceButton = new JButton("Add money");
    JLabel storeGamesLabel=new JLabel("Store games: "+library.getStoreGamesNames());
   
    JTextField buyField = new JTextField(10);
    JLabel buyLabel = new JLabel("Enter the name of a game to buy it:");
    JButton buyButton = new JButton("Buy game");


    JTextField deleteField=new JTextField(10);
    JLabel deleteLabel=new JLabel("Enter the name of a game to delete it:");
    JButton deleteButton=new JButton("Delete");
   
    JLabel outputLabel=new JLabel();





    //UNFINISHED ELEMENTS FOR CREATING/PUBLISHING GAMES
    JButton createGameButton=new JButton("Create game");
    JButton publishButton=new JButton("Publish Game");
    JTextField userGameNameField=new JTextField(10);
    JLabel userGameNameLabel=new JLabel("Name of your game: ");
    JTextField userGamePriceField=new JTextField(10);
    JLabel userGamePriceLabel=new JLabel("Price of your game: ");
    JTextField userGameGenreField=new JTextField(10);
    JLabel userGameGenreLabel=new JLabel("Genre of your game(optional): ");

    JButton colorButton=new JButton("COLORS");
    frame.add(colorButton);
    JButton boringButton=new JButton("boring person");
    frame.add(boringButton);

    JButton backButton=new JButton("Back");
       

    // add components to JFrame in this order
    frame.add(nameLabel);
    frame.add(nameField);
    frame.add(createAccountButton);
    frame.add(accountLabel);




    //create game buttons
    frame.add(userGameNameLabel);
    frame.add(userGameNameField);
    frame.add(userGamePriceLabel);
    frame.add(userGamePriceField);
    frame.add(userGameGenreLabel);
    frame.add(userGameGenreField);
    frame.add(publishButton);
    frame.add(backButton);
    userGameNameLabel.setVisible(false);
    userGameNameField.setVisible(false);
    userGamePriceLabel.setVisible(false);
    userGamePriceField.setVisible(false);
    userGameGenreLabel.setVisible(false);
    userGameGenreField.setVisible(false);
    publishButton.setVisible(false);
    backButton.setVisible(false);



//colors
buyButton.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
deleteButton.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
balanceButton.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
createAccountButton.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
deleteField.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
buyField.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
balanceField.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
nameField.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGameNameLabel.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGameNameField.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGamePriceLabel.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGamePriceField.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGameGenreLabel.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGameGenreLabel.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGamePriceField.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGameGenreField.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
publishButton.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
backButton.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
createGameButton.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
colorButton.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
buyButton.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
deleteButton.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
balanceButton.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
createAccountButton.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
deleteField.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
buyField.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
balanceField.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
nameField.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
deleteLabel.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
buyLabel.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
balanceLabel.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
storeGamesLabel.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
accountLabel.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
nameLabel.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGameNameLabel.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGameNameField.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGamePriceLabel.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGamePriceField.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGameGenreLabel.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGameGenreLabel.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGamePriceField.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGameGenreField.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
publishButton.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
backButton.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
createGameButton.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
colorButton.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));



//color button
colorButton.addActionListener(new ActionListener() {
  public void actionPerformed(ActionEvent e)
  {
buyButton.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
deleteButton.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
balanceButton.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
createAccountButton.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
deleteField.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
buyField.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
balanceField.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
nameField.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGameNameLabel.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGameNameField.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGamePriceLabel.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGamePriceField.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGameGenreLabel.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGameGenreLabel.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGamePriceField.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGameGenreField.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
publishButton.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
backButton.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
createGameButton.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
colorButton.setBackground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
buyButton.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
deleteButton.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
balanceButton.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
createAccountButton.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
deleteField.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
buyField.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
balanceField.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
nameField.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
deleteLabel.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
buyLabel.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
balanceLabel.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
storeGamesLabel.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
accountLabel.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
nameLabel.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGameNameLabel.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGameNameField.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGamePriceLabel.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGamePriceField.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGameGenreLabel.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGameGenreLabel.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGamePriceField.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
userGameGenreField.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
publishButton.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
backButton.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
createGameButton.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
colorButton.setForeground(new Color(((int)(Math.random()*255)),((int)(Math.random()*255)),((int)(Math.random()*255))));
  }});



  
//color button
boringButton.addActionListener(new ActionListener() {
  public void actionPerformed(ActionEvent e)
  {
buyButton.setBackground(new Color(255,255,255));
deleteButton.setBackground(new Color(255,255,255));
balanceButton.setBackground(new Color(255,255,255));
createAccountButton.setBackground(new Color(255,255,255));
deleteField.setBackground(new Color(255,255,255));
buyField.setBackground(new Color(255,255,255));
balanceField.setBackground(new Color(255,255,255));
nameField.setBackground(new Color(255,255,255));
userGameNameLabel.setBackground(new Color(255,255,255));
userGameNameField.setBackground(new Color(255,255,255));
userGamePriceLabel.setBackground(new Color(255,255,255));
userGamePriceField.setBackground(new Color(255,255,255));;
userGameGenreLabel.setBackground(new Color(255,255,255));
userGameGenreLabel.setBackground(new Color(255,255,255));
userGamePriceField.setBackground(new Color(255,255,255));
userGameGenreField.setBackground(new Color(255,255,255));
publishButton.setBackground(new Color(255,255,255));;
backButton.setBackground(new Color(255,255,255));
createGameButton.setBackground(new Color(255,255,255));
colorButton.setBackground(new Color(255,255,255));

buyButton.setForeground(new Color(0,0,0));
deleteButton.setForeground(new Color(0,0,0));
balanceButton.setForeground(new Color(0,0,0));
createAccountButton.setForeground(new Color(0,0,0));
deleteField.setForeground(new Color(0,0,0));
buyField.setForeground(new Color(0,0,0));
balanceField.setForeground(new Color(0,0,0));
nameField.setForeground(new Color(0,0,0));
deleteLabel.setForeground(new Color(0,0,0));
buyLabel.setForeground(new Color(0,0,0));
balanceLabel.setForeground(new Color(0,0,0));
storeGamesLabel.setForeground(new Color(0,0,0));
accountLabel.setForeground(new Color(0,0,0));
nameLabel.setForeground(new Color(0,0,0));
userGameNameLabel.setForeground(new Color(0,0,0));
userGameNameField.setForeground(new Color(0,0,0));
userGamePriceLabel.setForeground(new Color(0,0,0));
userGamePriceField.setForeground(new Color(0,0,0));
userGameGenreLabel.setForeground(new Color(0,0,0));
userGameGenreLabel.setForeground(new Color(0,0,0));
userGamePriceField.setForeground(new Color(0,0,0));
userGameGenreField.setForeground(new Color(0,0,0));
publishButton.setForeground(new Color(0,0,0));
backButton.setForeground(new Color(0,0,0));
createGameButton.setForeground(new Color(0,0,0));
colorButton.setForeground(new Color(0,0,0));
  }});


 
    buyButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e)
    {
      // Create an object of your class with the form inputs
      String input=buyField.getText();
      boolean gameFound=false;
      for(int i=0;i<library.getStoreGamesList().size();i++){
        if(library.getStoreGamesList().get(i).getName().equals(input)){
          outputLabel.setText(library.buy(library.getStoreGamesList().get(i)));
          gameFound=true;
          storeGamesLabel.setText("Store games: "+library.getStoreGamesNames());
          accountLabel.setText(library.toString());
          break;
        }
      }
      if(gameFound==false)outputLabel.setText("Game doesn't exist in the store.");
 
    }});
    deleteButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e)
    {
      String input=deleteField.getText();
      boolean gameFound=false;
      for(int i=0;i<library.getOwnedGamesList().size();i++){
        if(library.getOwnedGamesList().get(i).getName().equals(input)){
          outputLabel.setText(library.delete(library.getOwnedGamesList().get(i)));
          storeGamesLabel.setText("Store games: "+library.getStoreGamesNames());
          accountLabel.setText(library.toString());
          gameFound=true;
          break;
        }
      }
      if(gameFound==false)outputLabel.setText("Game doesn't exist in the library.");
 
    }});
  // add event listener for button click
 
  balanceButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e){
      if(Double.parseDouble(balanceField.getText())<=0)outputLabel.setText("Error! Can only add positive numbers to balance.");
      else{
        library.setBalance(library.getBalance()+Double.parseDouble(balanceField.getText()));
        accountLabel.setText(library.toString());
        outputLabel.setText("");
      }
    }
  });
 


  createGameButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e){
      accountLabel.setVisible(false);
      balanceLabel.setVisible(false);
      balanceField.setVisible(false);
      balanceButton.setVisible(false);
      storeGamesLabel.setVisible(false);
      buyLabel.setVisible(false);
      buyField.setVisible(false);
      buyButton.setVisible(false);
      deleteLabel.setVisible(false);
      deleteField.setVisible(false);
      deleteButton.setVisible(false);
      createGameButton.setVisible(false);


      outputLabel.setText("");
      userGameNameLabel.setVisible(true);
      userGameNameField.setVisible(true);
      userGamePriceLabel.setVisible(true);
      userGamePriceField.setVisible(true);
      userGameGenreLabel.setVisible(true);
      userGameGenreField.setVisible(true);
      publishButton.setVisible(true);
      backButton.setVisible(true);
    }
  });
  publishButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e){
      try{
        videoGame tempGame;
        tempGame=new videoGame(userGameNameField.getText(), Double.parseDouble(userGamePriceField.getText()));
        if(!userGameGenreField.getText().equals(""))tempGame.setGenre(userGameGenreField.getText()  );
        library.publishGame(tempGame);
        outputLabel.setText("Game published!");
        storeGamesLabel.setText("Store games: "+library.getStoreGamesNames());
      }catch(NumberFormatException ex){
        outputLabel.setText("You have to enter both the name and price of the game!");
      }
    }
  });
  backButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e)
    {
      accountLabel.setVisible(true);
      balanceLabel.setVisible(true);
      balanceField.setVisible(true);
      balanceButton.setVisible(true);
      storeGamesLabel.setVisible(true);
      buyLabel.setVisible(true);
      buyField.setVisible(true);
      buyButton.setVisible(true);
      deleteLabel.setVisible(true);
      deleteField.setVisible(true);
      deleteButton.setVisible(true);
      createGameButton.setVisible(true);


      outputLabel.setText("");
      userGameNameLabel.setVisible(false);
      userGameNameField.setVisible(false);
      userGamePriceLabel.setVisible(false);
      userGamePriceField.setVisible(false);
      userGameGenreLabel.setVisible(false);
      userGameGenreField.setVisible(false);
      publishButton.setVisible(false);
      backButton.setVisible(false);
    }});
  createAccountButton.addActionListener(new ActionListener() {
  public void actionPerformed(ActionEvent e)
  {
    // Create an object of your class with the form inputs
    library.setAccountName(nameField.getText());
    accountLabel.setText(library.toString());




    frame.add(balanceLabel);
    frame.add(balanceField);
    frame.add(balanceButton);




    frame.add(storeGamesLabel);




    frame.add(buyLabel);
    frame.add(buyField);
    frame.add(buyButton);




    frame.add(deleteLabel);
    frame.add(deleteField);
    frame.add(deleteButton);


    frame.add(createGameButton);




    frame.add(outputLabel);




    frame.remove(nameLabel);
    frame.remove(nameField);
    frame.remove(createAccountButton);
   
   
    // end of actionlistener
















   
    // print out in label using c.toString()
 
    // Uncomment to write to the file output.txt
    /*
     try {
    FileWriter file = new FileWriter("output.txt", true); // true appends
    file.write(c  + "\n" );
    file.close();
   
  } catch (IOException ex) {
    System.out.println("An I/O error occurred.");
    ex.printStackTrace();
  }
     */
   
  }}); // end of actionlistener
 
  // make the frame visible
  frame.setVisible(true);
   






  }
 
}







