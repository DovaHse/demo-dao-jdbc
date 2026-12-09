package model.dao;

import db.DB;
import db.DbException;
import model.Department;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDaoJDBC implements DepartmentDao{

    private Connection conn;


    public DepartmentDaoJDBC(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void insert(Department obj) {
        PreparedStatement st = null;
        ResultSet rs = null;
        try {
            st = conn.prepareStatement(
                        "INSERT INTO department "
                            + "(Name) "
                            + "VALUES "
                            + "(?) ",
                            Statement.RETURN_GENERATED_KEYS);

                        st.setString(1, obj.getName());

            int rowsInserted = st.executeUpdate();

            if (rowsInserted > 0){
                 rs = st.getGeneratedKeys();
                 if (rs.next()){
                     int id = rs.getInt(1);
                     obj.setId(id);
                 }
            }
            else {
                throw new DbException("No rows inserted! ");
            }

        }
        catch (SQLException e){
             throw new DbException(e.getMessage());
        }
        finally {
            DB.closeStatement(st);
            DB.closeResultSet(rs);
        }

    }

    @Override
    public void update(Department obj) {
        PreparedStatement st = null;
        try {
            st = conn.prepareStatement(
                                "UPDATE department "
                                    + "SET NAME = ? "
                                    + "WHERE Id = ? ");

            st.setString(1, obj.getName());
            st.setInt(2, obj.getId());

            st.executeUpdate();
        }
        catch (SQLException e){
            throw new DbException(e.getMessage());
        }
        finally {
            DB.closeStatement(st);
        }


    }

    @Override
    public void deleteById(Integer id) {
        PreparedStatement st = null;
        try {
            st = conn.prepareStatement("DELETE FROM department WHERE Id = ? ");

            st.setInt(1, id);

            st.executeUpdate();
        }
        catch (SQLException e){
            throw new DbException(e.getMessage());
        }
        finally {
            DB.closeStatement(st);
        }


    }

    @Override
    public Department findById(Integer id) {
        PreparedStatement st = null;
        ResultSet rs = null;
        try {
            st = conn.prepareStatement(
                    "SELECT * FROM department "
                            + "WHERE department.id = ?");

            st.setInt(1, id);
            rs = st.executeQuery();
            if (rs.next()) {

                return instantiateDepartment(rs);
            }
            return null;
        }
        catch (SQLException e){
            throw new DbException(e.getMessage());
        }
        finally {
            DB.closeStatement(st);
            DB.closeResultSet(rs);
        }

    }
    private Department instantiateDepartment(ResultSet rs) throws SQLException{
        Department department = new Department();
        department.setName(rs.getString("Name"));
        department.setId(rs.getInt("Id"));


        return department;
    }

    @Override
    public List<Department> findAll() {
        PreparedStatement st = null;
        ResultSet rs = null;

        List<Department> finder = new ArrayList<>();

        try {
            st = conn.prepareStatement(
                    "SELECT * FROM department "
                    + "ORDER BY Name ");

            rs = st.executeQuery();
            while (rs.next()){
                finder.add(instantiateDepartment(rs));
            }

        } catch (SQLException e){
            throw new DbException(e.getMessage());
        }
        finally {
            DB.closeStatement(st);
            DB.closeResultSet(rs);
        }



        return finder;
    }
}
