package dao;
import model.Student;
import java.sql.Connection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import util.DBUtil;


public class StudentDAO {
   //Add Student
    public void addStudent(Student s) {
        String sql = "INSERT INTO students VALUES(?, ?, ?, ?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, s.getId());
            ps.setString(2, s.getName());
            ps.setInt(3, s.getAge());
            ps.setDouble(4, s.getMarks());

            ps.executeUpdate();
            System.out.println("Student added successfully!");

        }
        catch (Exception e) {
            System.out.println("Error adding student");
        }
    }
    //Delete Student
    public void deleteStudent(int id)
    {
        String sql = "DELETE FROM students WHERE id = ?";
        try(Connection con = DBUtil.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Student deleted successfully!" : "Student not found!" );
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    //Search by ID
    public Student searchById(int id)
    {
        String sql = "SELECT * FROM students WHERE id = ?";
        try(Connection con = DBUtil.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getDouble("marks")
                );
            }
        }
            catch(Exception e)
            {
                e.printStackTrace();
            }
            return null;
        }
        //Get all students
        public List<Student> getAllStudents(){
            List<Student> list = new ArrayList<>();
             String sql = "SELECT * FROM students";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getDouble("marks")
                ));
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

        // Sort by marks
        public List<Student> sortByMarks() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY marks DESC";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getDouble("marks")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    }


