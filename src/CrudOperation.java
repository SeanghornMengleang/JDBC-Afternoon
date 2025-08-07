import java.nio.file.Path;
import java.sql.*;
import java.util.Scanner;

public class CrudOperation {
        //Define url ,username, password
        //Crate connection instance,register with driver mamager
        //Prepare sql statement
        //ResultSet to hold the result
        //Close connnection
    private final static String URL ="jdbc:postgresql://localhost:5432/library_db";
    private final static String USERNAME="postgres";
    private final static String PASSWORD="12345";

    private final static Scanner SCANNER = new Scanner(System.in);

void createBook() throws SQLException{
    System.out.println("Enter book title: ");
    String title = SCANNER.nextLine();
    System.out.println("Enter book author: ");
    String author= SCANNER.nextLine();

    Connection conn = DriverManager.getConnection(URL,USERNAME,PASSWORD);
    String sql= """
            insert into books(title,author)
            values(?,?) 
            """;
    PreparedStatement ps= conn.prepareStatement(sql);
    ps.setString(1,title);
    ps.setString(2,author);
    int rowsAffected =ps.executeUpdate();
    if(rowsAffected >0){
        System.out.println("Insert successfully");
    }else{
        System.out.println("Failed to insert");
    }


}
public void findByTitle() throws SQLException{
    System.out.println("Enter book title: ");
    String title = SCANNER.nextLine();


    Connection conn= DriverManager.getConnection(URL,USERNAME,PASSWORD);

    String sql= """
            select * from books where title ?
            """;

    PreparedStatement ps= (PreparedStatement) conn.createStatement();
    ps.setString(1,"%"+title+"%");

    ResultSet rs= ps.executeQuery();
    while(rs.next()){
        Book book = new Book(
            rs.getInt("id"),
                rs.getString("title"),
                rs.getString("author")
        );
        System.out.println(book);
    }
}
public void updateById() throws SQLException{
    System.out.println("Enter to id to update :");
    int id  =Integer .parseInt(SCANNER.nextLine());
    if(!existById(id)){
        System.out.println("Book not found");
        return;

    }
    System.out.println("Enter new title :");
    String tite = SCANNER.nextLine();
    System.out.println("Enter new auther: ");
    String author = SCANNER.nextLine();
    Connection conn= DriverManager.getConnection(URL,USERNAME,PASSWORD);
    String sql= """
            update books
            settitle = ? ,author= ?
            where id =?
            
            """;
    PreparedStatement ps =conn.prepareStatement(sql);
    ps.setString(1,tite);
    ps.setString(2,author);
    ps.setInt(3,id);

    int rowsAffected = ps.executeUpdate();
    if(rowsAffected >0){
        System.out.println("Updated");
    }else{
        System.out.println("Failed");
    }
}
public static  boolean existById( int id) throws SQLException{
    Connection conn= DriverManager.getConnection(URL,USERNAME,PASSWORD);

    String sql= "select 1 from books where id = ?";
    PreparedStatement ps = conn.prepareStatement(sql);
    ps.setInt(1,id);
    ResultSet rs = ps.executeQuery();

    return rs.next();
}
}
