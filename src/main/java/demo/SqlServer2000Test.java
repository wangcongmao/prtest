package demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class SqlServer2000Test {
    public static void main(String[] args) {

        String url = "jdbc:jtds:sqlserver://123.56.140.194:11433/MyBusinessDB";
        String user = "sa";
        String password = "Ww2052315096";

        try {
            Class.forName("net.sourceforge.jtds.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("连接成功！");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT name FROM sysobjects WHERE xtype='U'");
            while(rs.next()){
                System.out.println("表名: " + rs.getString("name"));
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
