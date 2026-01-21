import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class SearchDialog extends JDialog 
{
    private JTextField nameField;
    private JTextField phoneField;
    private JComboBox<Category> categoryComboBox;
    
    private String searchName;
    private String searchPhone;
    private Integer searchCategoryId;
    
    public SearchDialog(Frame parent, DatabaseHelper db) 
    {
        super(parent, "Search", true);
        setSize(300, 200);
        setLayout(new GridLayout(4, 2));
        
        add(new JLabel("First Name:"));
        nameField = new JTextField();
        add(nameField);
        
        add(new JLabel("Phone number:"));
        phoneField = new JTextField();
        add(phoneField);
        
        add(new JLabel("Category:"));
        categoryComboBox = new JComboBox<>();
        categoryComboBox.addItem(null);
        List<Category> categories = db.getAllCategories();
        for (Category cat : categories) 
        {
            categoryComboBox.addItem(cat);
        }
        add(categoryComboBox);
        
        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                searchName = nameField.getText();
                searchPhone = phoneField.getText();
                Category selected = (Category) categoryComboBox.getSelectedItem();
                searchCategoryId = (selected != null) ? selected.getId() : null;
                dispose();
            }
        });
        add(searchButton);
        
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
        
        setLocationRelativeTo(parent);
    }
    
    public String getSearchName() {return searchName;}
    
    public String getSearchPhone() {return searchPhone;}
    
    public Integer getSearchCategoryId() {return searchCategoryId;}
}