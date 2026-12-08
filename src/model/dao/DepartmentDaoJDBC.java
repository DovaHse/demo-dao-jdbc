package model.dao;

import db.DB;
import db.DbException;
import model.Department;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class DepartmentDaoJDBC implements DepartmentDao{

    private Connection conn;


    public DepartmentDaoJDBC(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void insert(Department obj) {

    }

    @Override
    public void update(Department obj) {

    }

    @Override
    public void deleteById(Integer id) {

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
                instantiateDepartment(rs);
                Department dep = new Department();
                dep.setId(rs.getInt("Id"));
                dep.setName(rs.getString("Name"));
                return dep;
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
        return List.of();
    }
}
