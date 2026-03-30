import java.sql.*;

import static java.sql.DriverManager.getConnection;

public class EmployeeApp{
    public static void main(String[] args){
        String url = "jdbc:mysql://localhost:3306/company";
        String username = "root";
        String password = "Subuyadav@123";
        Connection con = null;
        try {
            // 1. CONNECT TO DATABASE
            con = DriverManager.getConnection(url,username,password);
            // 2. START TRANSACTION (manual control)
            con.setAutoCommit(false);
            //  3. SQL QUERIES
            String sql = "insert into employee(name,salary) values(?,?)"; //insert // insert(batch)
            String sql2 = "SELECT * FROM employee WHERE salary BETWEEN ? AND ? AND name LIKE ?";// select with where conditions
            String sql3 = "update employee set salary=? where id=?";      //update
            String sql4 = "delete from employee where id=?";               // delete
            //  4. PREPARE STATEMENTS
            PreparedStatement ps = con.prepareStatement(sql);
            PreparedStatement ps2 = con.prepareStatement(sql2);
            PreparedStatement ps3 = con.prepareStatement(sql3);
            PreparedStatement ps4 = con.prepareStatement(sql4);

            //   BATCH INSERT (multiple records together)
            ps.setString(1, "Mahi");
            ps.setDouble(2,1000);
            ps.addBatch();

            ps.setString(1, "isha");
            ps.setDouble(2,2000);
            ps.addBatch();

            ps.setString(1, "nisa");
            ps.setDouble(2,3000);
            ps.addBatch();

            ps.executeBatch();
            //  LOOP INSERT
            for(int i=1; i<=5; i++) {
                ps.setString(1, "emp" + i);
                ps.setDouble(2, i * 1000);
                ps.addBatch();
            }
            ps.executeBatch();
            //  SINGLE INSERT
            ps.setString(1,"John");
            ps.setDouble(2,15000.00);
            ps.executeUpdate();

            ps.setString(1,"saki");
            ps.setDouble(2,10000.00);
            ps.executeUpdate();
            //  UPDATE
            ps3.setDouble(1,20000.00);
            ps3.setInt(2,1);
            ps3.executeUpdate(); //

            //  DELETE
            // ps4.setInt(1,1);
            // ps4.executeUpdate();
            // COMMIT
            con.commit();
            // select
            ps2.setInt(1, 10000);
            ps2.setInt(2, 30000);
            ps2.setString(3, "%a%");
            // SELECT (READ DATA)
            ResultSet rs = ps2.executeQuery();
            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double salary = rs.getDouble("salary");
                System.out.println(id + " " + name + " " + salary);
            }
            rs.close();
            ps.close();
            ps2.close();
            ps3.close();
            // ps4.close();
            con.close();
        } catch (SQLException e) {
            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            throw new RuntimeException(e);
        }
    }
}
