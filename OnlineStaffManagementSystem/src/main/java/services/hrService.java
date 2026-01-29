package services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import controller.DBConnect;
import model.HRManager;

public class hrService {

    // Validate login credentials securely
    public boolean validate(HRManager hrManager) {
        try {
            Connection con = DBConnect.getConnection();
            String query = "SELECT * FROM hr_manager WHERE Husename = ? AND Hpassword = ?";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setString(1, hrManager.getHusename());
            stmt.setString(2, hrManager.getHpassword());

            ResultSet rs = stmt.executeQuery();
            return rs.next(); // true if record exists

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    //  Fetch full HR manager details securely
    public HRManager getHRDetails(String husename) {
        HRManager hr = null;

        try {
            Connection con = DBConnect.getConnection();
            String query = "SELECT * FROM hr_manager WHERE Husename = ?";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setString(1, husename);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                hr = new HRManager();
                hr.setHR_ID(rs.getString("HR_ID"));
                hr.setName(rs.getString("name"));
                hr.setEmail(rs.getString("email"));
                hr.setContact(rs.getString("contact"));
                hr.setHusename(rs.getString("Husename"));
                hr.setHpassword(rs.getString("Hpassword"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return hr;
    }
}
