package database;

import getterandsetter.ItemModel;
import getterandsetter.RegisterModel;

import javax.swing.*;
import java.io.FileInputStream;
import java.net.ConnectException;
import java.sql.*;

public class DbOperations {

    public static ResultSet login(String email,String pass){
        ResultSet rs = null;
        try{
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from register where email=? and password=?");
            ps.setString(1,email);
            ps.setString(2,pass);
            rs = ps.executeQuery();
        }
        catch (Exception e){
            e.printStackTrace();
        }

        return rs;

    }

    public static boolean register(RegisterModel gt) {
        boolean registration_status=false;

        try{
            Connection con = DbConnection.getConnection();


            PreparedStatement ps = con.prepareStatement("insert into register values(?,?,?,?,?,?)");
            ps.setString(1,gt.getName());
            ps.setString(2,gt.getEmail());
            ps.setString(3, gt.getPassword());
            ps.setString(4,gt.getPhone_no());
            ps.setString(5,gt.getGender());
            ps.setString(6,gt.getModule());

            int i =ps.executeUpdate();
            if(i>0){
               registration_status=true;
            }
            ps.close();
            con.close();
        }
        catch (Exception e){
            e.printStackTrace();
        }

        return registration_status;
    }

    public static ResultSet getAllEmployeeData(){
        ResultSet rs = null;
        try{
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from register where module='Employee'");

             rs = ps.executeQuery();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return rs;
    }
    public static ResultSet getAllItemData(){
        ResultSet rs = null;
        try{
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from items ");
            rs = ps.executeQuery();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return rs;
    }

    public static ResultSet getSelectedEmployee(String selected_email){
        ResultSet rs;
        try{
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from register where email=?");
            ps.setString(1,selected_email);
            rs = ps.executeQuery();


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return rs;
    }

    public static boolean updateEmployeeDetails(RegisterModel rm){
        try{
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("update register set name=?,password=?,gender=?,phone_no=? where email=?");
            ps.setString(1,rm.getName());
            ps.setString(2,rm.getPassword());
            ps.setString(3,rm.getGender());
            ps.setString(4,rm.getPhone_no());
            ps.setString(5,rm.getEmail());

            int i = ps.executeUpdate();
            if(i>0) return true;
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
    public static boolean updateItemDetails(ItemModel im){
        try{
            Connection con = DbConnection.getConnection();

            String sql;
            PreparedStatement ps;

            if (im.getItemImage() != null) {
                sql = "UPDATE items SET item_name=?, item_price=?, item_category=?, item_desc=?, item_img=? WHERE item_id=?";
                ps = con.prepareStatement(sql);

                ps.setString(1, im.getItemName());
                ps.setString(2, im.getItemPrice());
                ps.setString(3, im.getItemCategory());
                ps.setString(4, im.getItemDescription());
                ps.setBinaryStream(5, im.getItemImage());
                ps.setString(6, im.getItemId());
            } else {
                sql = "UPDATE items SET item_name=?, item_price=?, item_category=?, item_desc=? WHERE item_id=?";
                ps = con.prepareStatement(sql);

                ps.setString(1, im.getItemName());
                ps.setString(2, im.getItemPrice());
                ps.setString(3, im.getItemCategory());
                ps.setString(4, im.getItemDescription());
                ps.setString(5, im.getItemId());
            }

            ps.executeUpdate();


            int i = ps.executeUpdate();
            if(i>0) return true;
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
    public static boolean deleteEmployeeDetails(String email){
        try{
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("delete from register  where email=?");
            ps.setString(1,email);

            int i = ps.executeUpdate();
            if(i>0) return true;
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
    public static boolean deleteItemDetails(String itemid){
        try{
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("delete from items  where item_id=?");
            ps.setString(1,itemid);

            int i = ps.executeUpdate();
            if(i>0) return true;
        }
        catch (Exception e){
            e.printStackTrace();
        }




        return false;
    }

    public static boolean addItems(FileInputStream fis,String... str){
        boolean status = false;
        try{
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("insert into items values(?,?,?,?,?,?)");
            ps.setString(1,str[0]);
            ps.setString(2,str[1]);
            ps.setString(3,str[2]);
            ps.setString(4,str[3]);
            ps.setString(5,str[4]);
            ps.setBinaryStream(6,fis);

            int i =ps.executeUpdate();

            if(i>0){
                status=true;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        return status;

    }

    public static ImageIcon getImage(String itemid){
        ImageIcon icon;
        try{
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from items where item_id=?");
            ps.setString(1,itemid);
            ResultSet rs = ps.executeQuery();
            rs.next();
            byte[] imagedata = rs.getBytes("item_img");
            icon = new ImageIcon(imagedata);
            System.out.println(icon);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return icon;

    }
    public static ResultSet getSelectedItem(String itemid){
        ResultSet rs;
        try{
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from items where item_id=?");
            ps.setString(1,itemid);
            rs = ps.executeQuery();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return rs;
    }
    public static boolean checkOldPassword(String old_password){
        boolean status= false;
        try{
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from register where email=? and password=?");
            ps.setString(1,"rishabhh405@gmail.com");
            ps.setString(2,old_password);

            ResultSet rs =ps.executeQuery();
            if(rs.next()){
                status=true;
            }
            return status;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static boolean checkOldPasswordEmployee(String old_password,String email){
        boolean status= false;
        try{
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from register where email=? and password=?");
            ps.setString(1,email);
            ps.setString(2,old_password);

            ResultSet rs =ps.executeQuery();
            if(rs.next()){
                status=true;
            }
            return status;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static boolean changePassword(String new_pass){
        boolean status = false;
        try{
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("update register set password=? where email=?");
            ps.setString(1,new_pass);
            ps.setString(2,"rishabhh405@gmail.com");
            int i = ps.executeUpdate();
            if(i>0) status = true;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return status;
    }
    public static boolean changePasswordEmployee(String new_pass,String email){
        boolean status = false;
        try{
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("update register set password=? where email=?");
            ps.setString(1,new_pass);
            ps.setString(2,email);
            int i = ps.executeUpdate();
            if(i>0) status = true;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return status;
    }

    public static boolean registerCustomerCart(String... str){
        boolean status = false;
        try{
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("insert into customer_details values(?,?,?,?,?)");
            ps.setString(1,str[0]);
            ps.setString(2,str[1]);
            ps.setString(3,str[2]);
            ps.setString(4,str[3]);
            ps.setString(5,str[4]);
            int i = ps.executeUpdate();
            if(i>0){
                status=true;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return status;


    }

    public static ResultSet customerExists(String phone_no){
        ResultSet rs;
        try{
            Connection con = DbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from customer_details where phone_no=? ");
            ps.setString(1,phone_no);
            rs = ps.executeQuery();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return rs;
    }


}

