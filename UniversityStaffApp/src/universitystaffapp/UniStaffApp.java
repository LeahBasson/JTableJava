package universitystaffapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;

public class UniStaffApp extends JFrame implements ItemListener{
    // combo box
    private JComboBox<String> cboDept;

    // labels
    private JLabel lblDept;
    private JLabel lblFirstName;
    private JLabel lblLastName;
    private JLabel lblEmpType;

    // textfields
    private JTextField txtFirstName;
    private JTextField txtLastName;

    // radio button
    private JRadioButton radPermanent;
    private JRadioButton radTemp;

    private ButtonGroup group;
    
    // panel
    private JPanel pnlEmpType;
    
    // table
    DefaultTableModel tableModel;
    JTable table;

    // constructor
    public UniStaffApp() {
        super("University Staff Application");

        setLayout(new GridLayout(5, 2));
        
        // panel
        pnlEmpType = new JPanel();
        
        pnlEmpType.setLayout(new GridLayout(2, 1));

        // labels
        lblDept = new JLabel("Department:");
        lblFirstName = new JLabel("First Name:");
        lblLastName = new JLabel("Last Name:");
        lblEmpType = new JLabel("Employment Type:");

        // combo box
        cboDept = new JComboBox();
        
        // text fields
        txtFirstName = new JTextField(10);
        txtLastName = new JTextField(10);

        // radio buttons
        radPermanent = new JRadioButton("Permanent");
        radTemp = new JRadioButton("Temporary");
        group = new ButtonGroup();
        
        // table
        tableModel = new DefaultTableModel();
        table = new JTable(tableModel);
        
        add(lblDept);
        
        cboDept.addItem("select");
        cboDept.addItem("Informatics & Design");
        cboDept.addItem("Applied Design");
        cboDept.addItem("Media & Communication");

        cboDept.addItemListener(this);

        add(cboDept);
        add(lblFirstName);
        add(txtFirstName);
        add(lblLastName);
        add(txtLastName);
        add(lblEmpType);
        
        group.add(radPermanent);
        group.add(radTemp);
        pnlEmpType.add(radPermanent);
        pnlEmpType.add(radTemp);
        
        add(pnlEmpType);
        
        
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        if (e.getStateChange() == ItemEvent.SELECTED) {
            String query = cboDept.getSelectedItem().toString();
            if (!query.equals("select")) {
                JOptionPane.showMessageDialog(null, query);
            }
        }

    }

}// end of class
