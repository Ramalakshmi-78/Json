package DatabaseToJson;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.*;

public class DbConnection {

    public static List<Details1> getStudents() throws Exception {

        List<Details1> list = new ArrayList<>();

        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/testdb", "root", "password");

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM student");

        while (rs.next()) {

        	Details1 s = new Details1(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getDouble("salary")
            );

            list.add(s);
        }

        return list;
    }
}