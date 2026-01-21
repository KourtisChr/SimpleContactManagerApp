import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper 
{
    private static final String DB_URL = "jdbc:sqlite:contacts.db";
    private Connection connect() 
    {
        Connection conn = null;
        try 
        {
            conn = DriverManager.getConnection(DB_URL);
        } catch (SQLException e) 
        {
            System.out.println("Connection ERROR: " + e.getMessage());
        }
        return conn;
    }
    
    public void createTables() 
    {
        String sqlCategories = "CREATE TABLE IF NOT EXISTS categories (" +
                               "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                               "name TEXT NOT NULL UNIQUE);";
        
        String sqlContacts = "CREATE TABLE IF NOT EXISTS contacts (" +
                             "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                             "first_name TEXT NOT NULL," +
                             "last_name TEXT NOT NULL," +
                             "phone TEXT," +
                             "email TEXT," +
                             "address TEXT," +
                             "category_id INTEGER," +
                             "FOREIGN KEY (category_id) REFERENCES categories(id));";
        
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) 
        {
            stmt.execute(sqlCategories);
            stmt.execute(sqlContacts);
//          addDefaultCategories();
        } 
        catch (SQLException e) 
        {
            System.out.println("Σφάλμα δημιουργίας πινάκων: " + e.getMessage());
        }
    }
    
//    // Προσθήκη default κατηγοριών
//    private void addDefaultCategories() 
//    {
//        String[] defaultCats = {"Φίλος", "Συνεργάτης", "Οικογένεια"};
//        for (String cat : defaultCats) {
//            if (getCategoryByName(cat) == null) {
//                insertCategory(new Category(cat));
//            }
//        }
//    }
    
//    public void insertCategory(Category category) 
//    {
//        String sql = "INSERT INTO categories(name) VALUES(?);";
//        try (Connection conn = connect();
//             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) 
//        {
//            pstmt.setString(1, category.getName());
//            pstmt.executeUpdate();
//            ResultSet rs = pstmt.getGeneratedKeys();
//            if (rs.next()) 
//            {
//                category.setId(rs.getInt(1));
//            }
//        } 
//        catch (SQLException e) 
//        {
//            System.out.println("Σφάλμα εισαγωγής κατηγορίας: " + e.getMessage());
//        }
//    }
    
    public List<Category> getAllCategories() 
    {
        List<Category> categories = new ArrayList<>();
        String sql = "SELECT * FROM categories;";
        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) 
        {
            while (rs.next()) 
            {
                categories.add(new Category(rs.getInt("id"), rs.getString("name")));
            }
        } 
        catch (SQLException e) 
        {
            System.out.println("ERROR " + e.getMessage());
        }
        return categories;
    }
    
    public Category getCategoryByName(String name) 
    {
        String sql = "SELECT * FROM categories WHERE name = ?;";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) 
        {
            pstmt.setString(1, name);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) 
            {
                return new Category(rs.getInt("id"), rs.getString("name"));
            }
        } 
        catch (SQLException e) 
        {
            System.out.println("Σφάλμα εύρεσης κατηγορίας: " + e.getMessage());
        }
        return null;
    }
    
    public void insertContact(Contact contact) 
    {
        String sql = "INSERT INTO contacts(first_name, last_name, phone, email, address, category_id) VALUES(?,?,?,?,?,?);";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) 
        {
        	
            pstmt.setString(1, contact.getFirstName());
            pstmt.setString(2, contact.getLastName());
            pstmt.setString(3, contact.getPhone());
            pstmt.setString(4, contact.getEmail());
            pstmt.setString(5, contact.getAddress());
            pstmt.setInt(6, contact.getCategoryId());
            pstmt.executeUpdate();
           
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) 
            {
                contact.setId(rs.getInt(1));
            }
        } 
        catch (SQLException e) 
        {
            System.out.println("ERROR insert contact " + e.getMessage());
        }
    }
    
    public List<Contact> getAllContacts() 
    {
        List<Contact> contacts = new ArrayList<>();
        String sql = "SELECT * FROM contacts;";
        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) 
        {
            while (rs.next()) 
            {
                contacts.add(new Contact(rs.getInt("id"), 
                					   	 rs.getString("first_name"), 
                						 rs.getString("last_name"),
                                         rs.getString("phone"), 
                                         rs.getString("email"), 
                                         rs.getString("address"),
                                         rs.getInt("category_id")));
            }
        } 
        catch (SQLException e) 
        {
            System.out.println("ERROR " + e.getMessage());
        }
        return contacts;
    }
    
    public void updateContact(Contact contact) 
    {
        String sql = "UPDATE contacts SET first_name = ?, last_name = ?, phone = ?, email = ?, address = ?, category_id = ? WHERE id = ?;";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) 
        {
            pstmt.setString(1, contact.getFirstName());
            pstmt.setString(2, contact.getLastName());
            pstmt.setString(3, contact.getPhone());
            pstmt.setString(4, contact.getEmail());
            pstmt.setString(5, contact.getAddress());
            pstmt.setInt(6, contact.getCategoryId());
            pstmt.setInt(7, contact.getId());
            pstmt.executeUpdate();
        } 
        catch (SQLException e) 
        {
            System.out.println("ERROR " + e.getMessage());
        }
    }
    
    public void deleteContact(int id) 
    {
        String sql = "DELETE FROM contacts WHERE id = ?;";
        try 
        (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) 
        {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
        catch (SQLException e) 
        {
            System.out.println("ERROR delete contact " + e.getMessage());
        }
    }
    
    public List<Contact> searchContacts(String name, String phone, Integer categoryId) 
    {
        List<Contact> contacts = new ArrayList<>();
        String sql = "SELECT * FROM contacts WHERE 1=1";
        if (name != null && !name.isEmpty()) 
        {
            sql += " AND (first_name LIKE ? OR last_name LIKE ?)";
        }
        if (phone != null && !phone.isEmpty()) 
        {
            sql += " AND phone LIKE ?";
        }
        if (categoryId != null) 
        {
            sql += " AND category_id = ?";
        }
        
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) 
        {
            int paramIndex = 1;
            if (name != null && !name.isEmpty()) 
            {
                pstmt.setString(paramIndex++, "%" + name + "%");
                pstmt.setString(paramIndex++, "%" + name + "%");
            }
            if (phone != null && !phone.isEmpty()) 
            {
                pstmt.setString(paramIndex++, "%" + phone + "%");
            }
            if (categoryId != null) 
            {
                pstmt.setInt(paramIndex++, categoryId);
            }
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) 
            {
                contacts.add(new Contact(rs.getInt("id"), 
                						 rs.getString("first_name"), 
                						 rs.getString("last_name"),
                                         rs.getString("phone"), 
                                         rs.getString("email"), 
                                         rs.getString("address"),
                                         rs.getInt("category_id")));
            }
        } 
        catch (SQLException e) 
        {
            System.out.println("Σφάλμα αναζήτησης: " + e.getMessage());
        }
        return contacts;
    }
    
    public Category getCategoryById(int id) 
    {
        String sql = "SELECT * FROM categories WHERE id = ?;";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) 
        {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) 
            {
                return new Category(rs.getInt("id"), rs.getString("name"));
            }
        } 
        catch (SQLException e) 
        {
            System.out.println("ERROR " + e.getMessage());
        }
        return null;
    }
}