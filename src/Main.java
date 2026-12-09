import model.Department;
import model.Seller;
import model.dao.DaoFactory;
import model.dao.DepartmentDaoJDBC;
import model.dao.SellerDao;
import model.dao.DepartmentDao;

import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        /*
        SellerDao sellerDao = DaoFactory.createSellerDao();

        System.out.println("=== TEST 1: seller findById ===");
        Seller seller = sellerDao.findById(3);
        System.out.println(seller);

        System.out.println("\n=== TEST 2: seller findById ===");
        Department department = new Department(2, null);
        List<Seller> list = sellerDao.findByDepartment(department);
        for (Seller obj : list){
            System.out.println(obj);
        }

        System.out.println("\n=== TEST 3: seller findAll ===");
        list = sellerDao.findAll();
        for (Seller obj : list){
            System.out.println(obj);
        }

        System.out.println("\n=== TEST 4: seller Insert ===");
        Seller newSeller = new Seller(null, "Greg", "greg@gmail.com", new Date(), 4000.0, department);
        sellerDao.insert(newSeller);
        System.out.println("Inserted! New id = " + newSeller.getId());

        System.out.println("\n=== TEST 5: SELLER UPDATE ===");
        seller = sellerDao.findById(1);
        seller.setName("Martha Wayne");
        sellerDao.update(seller);
        System.out.println("Update completed!");

        System.out.println("\n=== TEST 6: DELETE ===");
        System.out.println("Enter id for delete test: ");
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();
        sellerDao.deleteById(id);
        System.out.println("Delete completed");

        sc.close();

        */
        DepartmentDao departmentDao = DaoFactory.createDepartmentDao();

        System.out.println("\n=== TEST 1: Department findById ===");
        Department department = departmentDao.findById(2);
        System.out.println(department);

        System.out.println("\n=== TEST 2: Department findAll ===");
        List<Department> dep = departmentDao.findAll();
        for (Department dt : dep){
            System.out.println(dt);
        }
        /*
        System.out.println("\n=== TEST 3: Department Insert ===");
        Department nDepartment = new Department(null, "Forensics");
        departmentDao.insert(nDepartment);
        System.out.println("Inserted! " + nDepartment.getName() + " " + nDepartment.getId());

        */

        /*
        System.out.println("\n=== TEST 4: Department Delete ===");
        System.out.println("Enter id for delete test: ");
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();
        departmentDao.deleteById(id);
        System.out.println("Delete completed! ");

        sc.close();


         */
        System.out.println("\n=== TEST 5: Department Update ===");
        department = departmentDao.findById(4);
        department.setName("CSI");
        departmentDao.update(department);
        System.out.println("Update completed!");
    }
}