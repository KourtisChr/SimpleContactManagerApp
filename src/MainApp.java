import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.List;

public class MainApp extends JFrame 
{
    private DatabaseHelper db;
    private JList<Contact> contactList;
    private DefaultListModel<Contact> listModel;
    
    public MainApp() 
    {
        db = new DatabaseHelper();
        db.createTables();
        
        setTitle("Contact Manager App");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        listModel = new DefaultListModel<>();
        contactList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(contactList);
        
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        
        JButton addButton = new JButton("Add");
        addButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                addContact();
            }
        });
        
        JButton editButton = new JButton("Edit");
        editButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                editContact();
            }
        });
             
        JButton deleteButton = new JButton("Delete");
        deleteButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                deleteContact();
            }
        });
             
        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                searchContacts();
            }
        });
           
        JButton refreshButton = new JButton("View Contacts");
        refreshButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                loadContacts();
            }
        });
            
        JButton exportButton = new JButton("Export");
        exportButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                exportToCSV();
            }
        });
             
        JButton importButton = new JButton("Import");
        importButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                importFromCSV();
            }
        });
        
        add(scrollPane);
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(exportButton);
        buttonPanel.add(importButton);       
        add(buttonPanel, BorderLayout.SOUTH);
        
//        loadContacts();
    }
    
    private void loadContacts() 
    {
        listModel.clear();
        List<Contact> contacts = db.getAllContacts();
        for (Contact c : contacts) 
        {
            listModel.addElement(c);
        }
    }
    
    private void addContact() {
        ContactDialog dialog = new ContactDialog(this, db, null);
        dialog.setVisible(true);
        Contact newContact = dialog.getContact();
        if (newContact != null) 
        {
            db.insertContact(newContact);
            loadContacts();
        }
    }
    
    private void editContact() 
    {
        Contact selected = contactList.getSelectedValue();
        if (selected == null) 
        {
            JOptionPane.showMessageDialog(this, "Select a contact");
            return;
        }
        ContactDialog dialog = new ContactDialog(this, db, selected);
        dialog.setVisible(true);
        Contact updated = dialog.getContact();
        if (updated != null) 
        {
            db.updateContact(updated);
            loadContacts();
        }
    }
    
    private void deleteContact() 
    {
        Contact selected = contactList.getSelectedValue();
        if (selected == null) 
        {
            JOptionPane.showMessageDialog(this, "Select a contact");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure?", "Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) 
        {
            db.deleteContact(selected.getId());
            loadContacts();
        }
    }
    
    private void searchContacts() 
    {
        SearchDialog dialog = new SearchDialog(this, db);
        dialog.setVisible(true);
        String name = dialog.getSearchName();
        String phone = dialog.getSearchPhone();
        Integer catId = dialog.getSearchCategoryId();
        if (name != null || phone != null || catId != null) 
        {
            listModel.clear();
            List<Contact> results = db.searchContacts(name, phone, catId);
            for (Contact c : results) 
            {
                listModel.addElement(c);
            }
        }
    }
    
    private void exportToCSV() 
    {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) 
            {
                writer.write("ID,First_Name,Lats_Name,Phone_number,Email,Street,Category ID\n");
                List<Contact> contacts = db.getAllContacts();
                for (Contact c : contacts) 
                {
                    writer.write(c.getId() + "," + c.getFirstName() + "," + c.getLastName() + "," +
                                 c.getPhone() + "," + c.getEmail() + "," + c.getAddress() + "," +
                                 c.getCategoryId() + "\n");
                }
                JOptionPane.showMessageDialog(this, "Export Completed!");
            } 
            catch (IOException e) 
            {
                JOptionPane.showMessageDialog(this, "Export ERROR: " + e.getMessage());
            }
        }
    }
    
    private void importFromCSV() 
    {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) 
        {
            File file = chooser.getSelectedFile();
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) 
            {
                String line;
                reader.readLine(); 
                while ((line = reader.readLine()) != null) 
                {
                    String[] parts = line.split(",");
                    if (parts.length == 7) 
                    {
                     
                        Contact c = new Contact(parts[1], parts[2], parts[3], parts[4], parts[5], Integer.parseInt(parts[6]));
                        db.insertContact(c);
                    }
                }
                loadContacts();
                JOptionPane.showMessageDialog(this, "Import completed");
            } 
            catch (IOException | NumberFormatException e) 
            {
                JOptionPane.showMessageDialog(this, "Import ERROR" + e.getMessage());
            }
        }
    }
    
    public static void main(String[] args) 
    {
        SwingUtilities.invokeLater(new Runnable() 
        {
            @Override
            public void run() 
            {
                new MainApp().setVisible(true);
            }
        });
    }
}