import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
class JDBCDemo 
{
    public static void main(String[] args) 
    {
        int res = 0;
        Connection con = null;
        Statement st = null;
	try 
	{
        	//Load the JDBC driver (optional in newer versions)
         	Class.forName("com.mysql.cj.jdbc.Driver");
		// Establish the connection to the database
            	con = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_details", "root", "");
		// Create a statement object
           	st = con.createStatement();
		// SQL INSERT query
            	String query = "INSERT INTO employee_info(Employee_id, Employee_name, Employee_address) " +
                "VALUES (88, 'Veeranna', 'Jagannadh Theatre')";
		// Execute the query
           	res = st.executeUpdate(query);
		// Check the result
            	if (res == 1) 
		{
                	System.out.println("1 Row inserted successfully");
		} 
		else 
		{
                	System.out.println("Insertion failed!!! Check your code");
            	}

        } 
	catch (Exception e) 
	{
            	e.printStackTrace();
        } 
	finally 
	{
            	try 
		{
			// Close the connection and statement
                	if (st != null) 
			{
                    		st.close();
                	}
                			
			if (con != null) 
			{
                    
				con.close();
                	}
               } 	
		catch (Exception ex) 
		{
                
			ex.printStackTrace();
                }
        }
    }
}

