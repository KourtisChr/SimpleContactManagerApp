import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ContactDialog extends JDialog 
{
    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField phoneField;
    private JTextField emailField;
    private JTextField addressField;
    private JComboBox<Category> categoryComboBox;
    
    private Contact contact; 
    private boolean isEdit; 
    
    public ContactDialog(Frame parent, DatabaseHelper db, Contact existingContact) 
    {
        super(parent, "Επαφή", true);
        setSize(300, 300);
        setLayout(new GridLayout(7, 2));
        
        // Fields
        add(new JLabel("Όνομα:"));
        firstNameField = new JTextField();
        add(firstNameField);
        
        add(new JLabel("Επώνυμο:"));
        lastNameField = new JTextField();
        add(lastNameField);
        
        add(new JLabel("Τηλέφωνο:"));
        phoneField = new JTextField();
        add(phoneField);
        
        add(new JLabel("Email:"));
        emailField = new JTextField();
        add(emailField);
        
        add(new JLabel("Διεύθυνση:"));
        addressField = new JTextField();
        add(addressField);
        
        add(new JLabel("Κατηγορία:"));
        categoryComboBox = new JComboBox<>();
        List<Category> categories = db.getAllCategories();
        for (Category cat : categories) 
        {
            categoryComboBox.addItem(cat);
        }
        add(categoryComboBox);
        
    
        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                saveContact();
            }
        });
        add(saveButton);
        
        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                dispose();
            }
        });
        add(cancelButton);
        
        if (existingContact != null) 
        {
            isEdit = true;
            contact = existingContact;
            firstNameField.setText(contact.getFirstName());
            lastNameField.setText(contact.getLastName());
            phoneField.setText(contact.getPhone());
            emailField.setText(contact.getEmail());
            addressField.setText(contact.getAddress());
            categoryComboBox.setSelectedItem(db.getCategoryById(contact.getCategoryId()));
        } 
        else 
        {
            isEdit = false;
        }
        
        setLocationRelativeTo(parent);
    }
    
    private void saveContact() 
    {
        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();
        String phone = phoneField.getText();
        String email = emailField.getText();
        String address = addressField.getText();
        Category selectedCat = (Category) categoryComboBox.getSelectedItem();
        
        if (isEdit) 
        {
            contact.setFirstName(firstName);
            contact.setLastName(lastName);
            contact.setPhone(phone);
            contact.setEmail(email);
            contact.setAddress(address);
            contact.setCategoryId(selectedCat.getId());
        }
        else 
        {
            contact = new Contact(firstName, lastName, phone, email, address, selectedCat.getId());
        }
        dispose();
    }
    
    
    
    
    public Contact getContact() 
    {
        return contact;
    }
}