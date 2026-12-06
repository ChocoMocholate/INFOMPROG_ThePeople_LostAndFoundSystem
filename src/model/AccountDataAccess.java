import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.Connection;

public class AccountDataAccess extends DatabaseAccess {

  private String generateQueryString(String accountType) {

    try {

      if (accountType.equals("operational_staff"))

        return "operational_staff.staff_id";

      else if (accountType.equals("system_user"))

        return "system_user.user_id";

      else 
 
        throw new Exception("invalid account type");
 
    }

    catch (Exception e){

      super.printError(e);

    }

    return "null";
  }
  
  private String generateInsertString(String name, String email , int accountID, String phoneNumber){
  
    String accountIdString = Integer.toString(accountID);

    return "INSERT INTO account values(\'" + name + "\', \'" + email +  "\', \'" + phoneNumber + "\', \'" + accountIdString + "\')";

  }

  private String generateInsertString(String password, int accountID){
    
    return "INSERT INTO operational_staff values(\'" + password + "\', \'"   + accountID + "\')";

  }

  private String generateInsertString(int accountID, String profession ){
    
    return "INSERT INTO system_user values(\'" + profession + "\', \'"   + accountID + "\')";

  }

  //METHOD #1
  public boolean verifyEmail(String email) {
 
    String queriedString;

    boolean result = false;

    try {

      //connect to database
      super.connectToDatabase();
 
      super.statement = super.connection.createStatement();
 
      //query database
      super.results = statement.executeQuery("SELECT email FROM account" );

      while (results.next() && !result){ 

        queriedString = results.getString("email");
 
        if (queriedString.equals(email)){ 

          result = true; //early return

        }
      }

      if (!result)

        throw new Exception("email not found");
    }

    catch (SQLException e){

      super.printError(e);
 
    }

    catch (Exception e){
      
      super.printError(e);

    }

    finally {
 
      super.closeOpenClasses();

      return result;

    }
  }
 
  //METHOD #2
  public boolean verifyLogin(int idNumber, String email) {

    boolean isVerified = false;
 
    if (!verifyEmail(email)) return false;

    try {

      super.connectToDatabase();

      super.statement = super.connection.createStatement();
 
      super.results = super.statement.executeQuery("SELECT account_id FROM account WHERE account_id = " + Integer.toString(idNumber));

      while(super.results.next()) if (super.results.getInt("account_id") == idNumber) isVerified = true;


    }

    catch (SQLException e){

      super.printError(e);

    }

    finally {

      super.closeOpenClasses();

      return isVerified;

    }
  }
  
  
  //METHOD #3
  public boolean verifyLogin(String accountPassword, String email) {
 
    boolean isVerified = false;
 
    if (!verifyEmail(email)) return false;
    
    try {

      super.connectToDatabase();

      super.statement = super.connection.createStatement();
  
      super.results = super.statement.executeQuery("SELECT staff_password FROM account INNER JOIN operational_staff ON account.account_id = operational_staff.staff_id WHERE staff_password LIKE\"" + accountPassword + "\"" );
  
      while(super.results.next()) 

        if  (accountPassword.equals(super.results.getString("staff_password"))) 

          isVerified = true;
    }

    catch (SQLException e){

      super.printError(e);

    }

    finally {

      super.closeOpenClasses();
 
      return isVerified;

    }
  }

  public String typeOfAccount(int accountID) {
 
    String accountType = "NULL";
 
    try {
      super.connectToDatabase();
  
      super.statement = super.connection.createStatement();
  
      super.results = super.statement.executeQuery("SELECT staff_id FROM account INNER JOIN operational_staff ON account.account_id = operational_staff.staff_id" );

      while (super.results.next()){

      if( super.results.getInt("staff_id") == accountID) 

        accountType = "operational_staff";

      else 

        accountType = "system_user";

      }
    }

    catch (SQLException e){

      super.printError(e);
    }

    finally{

      super.closeOpenClasses();

      return accountType;

    }
  }

  public AccountModel fetchAccountData(int accountID) {
    
    AccountModel accountResult = null;

    try {

      String accountType = typeOfAccount (accountID);
      String queryString = generateQueryString(accountType);

      super.connectToDatabase();
  
      super.statement = super.connection.createStatement();
  
      super.results = super.statement.executeQuery("SELECT * FROM account INNER JOIN " + accountType + " ON " + " account.account_id = " + queryString +" WHERE account_id = " + idNumber);

      while (super.results.next()){

        if (super.results.getInt("account_id") == accountID) {

          String name = super.results.getString("name");

          String email = super.results.getString("email");

          int accountID = super.results.getInt("account_id");

          String phoneNumber = super.results.getString("phone_number");

          if(accountType.equals("system_user")){

            String profession = super.results.getString("profession");

            accountResult = new UserModel (profession, name, email, accountID, phoneNumber);

          }

          else{
  
            //insert ticketDataAccess here
            accountResult = new StaffModel(name, email, accountID, phoneNumber, "Place Holder");

          }
        }
      }

  //  TESTING PRINT STATEMENTS
      System.out.println("[DATA]");
      System.out.println(accountResult.getName());
      System.out.println(Integer.toString(accountResult.getAccountID()));
      System.out.println(accountResult.getPhoneNumber());
      System.out.println(accountResult.getEmail());
      if(accountType.equals("system_user")) System.out.println(((UserModel)accountResult).getProfession());
    }
    
    catch (SQLException e){

      super.printError(e);

    }

    finally{

      super.closeOpenClasses();

      return accountResult;


    }
  }

  public void inputNewAccount(AccountModel inputAccount, String typeOfAccount, String password){

    try {

      super.connectToDatabase();

      super.statement = super.connection.createStatement();

      String name = inputAccount.getName();
      String email = inputAccount.getEmail();
      int accountID = inputAccount.getAccountID();
      String phoneNumber = inputAccount.getPhoneNumber();

      String query = generateInsertString(name, email, accountID, phoneNumber);

      int resultOne = statement.executeUpdate(query);

      if (typeOfAccount.equals("system_user")){

        String profession = ((UserModel)inputAccount).getProfession();
      
        query = generateInsertString(accountID, profession);

      }

      else

        query = generateInsertString(password, accountID);
      
      int resultTwo = statement.executeUpdate(query);
      
      statement.executeQuery("COMMIT");

      if (resultOne > 0 && resultTwo > 0)

        System.out.println("insertion success");

      else

        throw new Exception ("insertion unsuccessful");
      
    }

    catch (SQLException e){

      super.printError(e);

    }

    catch (Exception e){

      super.printError(e);
      
    }

    finally {
      
      super.closeOpenClasses();

    }
  }

  public ArrayList<AccountModel> displayAllAccounts() {

    ArrayList<AccountModel> accountList = null;

    try {
      
      super.connectToDatabase();

      super.statement = super.connection.createStatement();
  
      super.results = super.statement.executeQuery("SELECT account_id FROM account");

      while (result.next()){

        AccountModel accountResult = fetchAccountData(results.getInteger("account_id"));

        accountList.add(accountResult);
        
      }

    }

    catch(SQLException e) {

      printError(e);

    }

    finally {

      super.closeOpenClasses();

      return accountList;
    }
  }
}
