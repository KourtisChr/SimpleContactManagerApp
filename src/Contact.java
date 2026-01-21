public class Contact {
    private int id; 
    private String firstName;
    private String lastName; 
    private String phone; 
    private String email; 
    private String address; 
    private int categoryId; 
    
    public Contact(String firstName, String lastName, String phone, String email, String address, int categoryId) 
    {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.categoryId = categoryId;
    }
   
    public Contact(int id, String firstName, String lastName, String phone, String email, String address, int categoryId) 
    {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.categoryId = categoryId;
    }
    
    public int getId() 
    {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    
    public String getFirstName() 
    {
        return firstName;
    }   
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() 
    {
        return lastName;
    }
    public void setLastName(String lastName) 
    {
        this.lastName = lastName;
    }
    
    public String getPhone() 
    {
        return phone;
    }  
    public void setPhone(String phone) 
    {
        this.phone = phone;
    }
    
    public String getEmail() 
    {
        return email;
    }
    public void setEmail(String email) 
    {
        this.email = email;
    }
    
    public String getAddress() 
    {
        return address;
    }
    public void setAddress(String address) 
    {
        this.address = address;
    }
    
    public int getCategoryId() 
    {
        return categoryId;
    }
    public void setCategoryId(int categoryId) 
    {
        this.categoryId = categoryId;
    }
    
    @Override
    public String toString() {
        return firstName + " " + lastName + " " + phone + " " + email + " " + address + " " + categoryId;
    }
}