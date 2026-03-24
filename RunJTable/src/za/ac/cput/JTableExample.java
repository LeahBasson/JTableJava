package za.ac.cput;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class JTableExample extends JFrame {

    DefaultTableModel tableModel;
    JTable table;
    
    //String columns []= {"Languages", "Employee"};;
    public JTableExample(){
      super("Simple Table App");
      tableModel = new DefaultTableModel();
      table = new JTable(tableModel);
      setGui();
    }

    public void setGui(){
      //tableModel.setColumnIdentifiers(columns);
      tableModel.addColumn("Languages");
      tableModel.addColumn("Employee");
      tableModel.insertRow(0, new Object[] { "CSS", "Radford"});
      tableModel.insertRow(0, new Object[] { "HTML5"} );
      tableModel.insertRow(0, new Object[] { "JavaScript", "John" });
      tableModel.addRow(new Object[] { "jQuery" });
      tableModel.insertRow(0, new Object[] { "AngularJS" });
      tableModel.insertRow(tableModel.getRowCount(), new Object[] { "ExpressJS" }); 
      add(new JScrollPane(table));
    }

}// end of class
