/*This class will not contain a main method because we will run it from other files by making an object of this class.

STEPS TAKEN FOR JDBC
1. Import JDBC Packages – Import the required JDBC classes using import java.sql.*;.
2. Load and Register the Driver – Load the database driver using Class.forName().
3. Establish the Connection – Establish a connection between Java and the database using DriverManager.getConnection().
4. Create a Statement – Create a Statement object to execute SQL queries.
5. Execute SQL Queries – Execute SQL commands using executeQuery() or executeUpdate().
6. Close the Connection – Close the ResultSet, Statement, and Connection objects after completing the operations.*/

package bank.management.system;

import com.mysql.cj.jdbc.Driver;

import javax.swing.plaf.nimbus.State;
import java.sql.*;

public class Conn {
    Connection c;
    Statement s;
    public Conn()
    {
        //MYSQL- EXTERNAL entity can have errors in connection----
        try {
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankmanagementsystem" , "root" , "VERY1234");
            s = c.createStatement();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public int executeUpdate(String query) throws SQLException
    {
        return s.executeUpdate(query);
    }

    // SELECT -> executeQuery (returns a ResultSet)
    public ResultSet executeQuery(String query) throws SQLException
    {
        return s.executeQuery(query);
    }

    // STEP 6: Close the ResultSet, Statement and Connection
    public void close()
    {
        try {
            if (s != null) s.close();   // close the Statement first
            if (c != null) c.close();   // then the Connection
            System.out.println("closed connection");
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

}
