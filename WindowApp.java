import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;

public class WindowApp extends JFrame {
    private JTable table;
    private DefaultTableModel model;
    
    public WindowApp() {
        setTitle("Удаление одинаковых столбцов");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        model = new DefaultTableModel();
        table = new JTable(model);
        
        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);
        
        JPanel panel = new JPanel();
        
        JButton loadBtn = new JButton("Открыть файл");
        loadBtn.addActionListener(e -> openFile());
        
        JButton saveBtn = new JButton("Сохранить файл");
        saveBtn.addActionListener(e -> saveFile());
        
        JButton processBtn = new JButton("Удалить одинаковые столбцы");
        processBtn.addActionListener(e -> process());
        
        panel.add(loadBtn);
        panel.add(saveBtn);
        panel.add(processBtn);
        
        add(panel, BorderLayout.SOUTH);
        
        setVisible(true);
    }
    
    private void openFile() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                File file = chooser.getSelectedFile();
                int[][] arr = ArrayProcessor.readFile(file.getPath());
                showInTable(arr);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Ошибка: " + e.getMessage());
            }
        }
    }
    
    private void saveFile() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                File file = chooser.getSelectedFile();
                int[][] arr = getFromTable();
                ArrayProcessor.writeFile(arr, file.getPath());
                JOptionPane.showMessageDialog(this, "Файл сохранен!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Ошибка: " + e.getMessage());
            }
        }
    }
    
    private void process() {
        try {
            int[][] arr = getFromTable();
            int[][] result = ArrayProcessor.removeSameColumns(arr);
            showInTable(result);
            JOptionPane.showMessageDialog(this, "Одинаковые столбцы удалены!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Ошибка: " + e.getMessage());
        }
    }
    
    private int[][] getFromTable() {
        int rows = model.getRowCount();
        int cols = model.getColumnCount();
        
        int[][] arr = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                Object val = model.getValueAt(i, j);
                if (val == null) {
                    arr[i][j] = 0;
                } else {
                    arr[i][j] = Integer.parseInt(val.toString());
                }
            }
        }
        
        return arr;
    }
    
    private void showInTable(int[][] arr) {
        int rows = arr.length;
        int cols = arr.length > 0 ? arr[0].length : 0;
        
        model.setRowCount(rows);
        model.setColumnCount(cols);
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                model.setValueAt(arr[i][j], i, j);
            }
        }
    }
    
    public static void main(String[] args) {
        new WindowApp();
    }
}