import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class AdvancedNotepad extends JFrame implements ActionListener {
    private JTextArea textArea;
    private JScrollPane scrollPane;
    private JMenuBar menuBar;
    private JMenu fileMenu, editMenu, formatMenu, helpMenu;
    private JMenuItem newItem, openItem, saveItem, exitItem;
    private JMenuItem cutItem, copyItem, pasteItem, selectAllItem;
    private JMenuItem fontItem, colorItem, bgColorItem;
    private JMenuItem aboutItem;
    private JFileChooser fileChooser;
    private JToolBar toolBar;
    private JLabel statusBar;

    public AdvancedNotepad() {
        setTitle("Advanced Notepad");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        mainPanel.setBackground(new Color(240, 240, 240));
        add(mainPanel);

        textArea = new JTextArea();
        textArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textArea.setBackground(new Color(255, 255, 255));
        textArea.setMargin(new Insets(10, 10, 10, 10));
        textArea.setCaretColor(new Color(0, 120, 215));
        
        scrollPane = new JScrollPane(textArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        createToolbar();
        mainPanel.add(toolBar, BorderLayout.NORTH);
        
        createStatusBar();
        mainPanel.add(statusBar, BorderLayout.SOUTH);

        createMenus();
        
        fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("Text Files", "txt"));

        setVisible(true);
    }
    
    private void createToolbar() {
        toolBar = new JToolBar();
        toolBar.setFloatable(false);
        toolBar.setBackground(new Color(240, 240, 240));
        toolBar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(200, 200, 200)));

        
        JButton newButton = createToolbarButton("New", "📄");
        JButton openButton = createToolbarButton("Open", "📂");
        JButton saveButton = createToolbarButton("Save", "💾");
        
        toolBar.add(newButton);
        toolBar.add(openButton);
        toolBar.add(saveButton);
        toolBar.addSeparator();
        

        JButton selectAllButton = createToolbarButton("SelectAll", "🗂️ SelectAll");
        JButton cutButton = createToolbarButton("Cut", "✂️ Cut");
        JButton copyButton = createToolbarButton("Copy", "📑 Copy");
        JButton pasteButton = createToolbarButton("Paste", "📋 Paste");

        toolBar.add(selectAllButton);
        toolBar.add(cutButton);
        toolBar.add(copyButton);
        toolBar.add(pasteButton);
    }
    
    private JButton createToolbarButton(String tooltip, String text) {
        JButton button = new JButton(text);
        button.setToolTipText(tooltip);
        button.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        button.setFocusPainted(false);
        button.setBackground(new Color(240, 240, 240));
        button.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        button.addActionListener(e -> {
            switch(tooltip) {
                case "New": newFile(); break;
                case "Open": openFile(); break;
                case "Save": saveFile(); break;
                case "SelectAll": textArea.selectAll(); break;
                case "Cut": textArea.cut(); break;
                case "Copy": textArea.copy(); break;
                case "Paste": textArea.paste(); break;
            }
        });
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(220, 220, 220));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(240, 240, 240));
            }
        });
        
        return button;
    }
    
    private void createStatusBar() {
        statusBar = new JLabel(" Ready");
        statusBar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(3, 5, 3, 5)
        ));
        statusBar.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusBar.setForeground(new Color(100, 100, 100));
    }
    
    private void createMenus() {
        menuBar = new JMenuBar();
        menuBar.setBackground(new Color(240, 240, 240));
        menuBar.setBorder(BorderFactory.createEmptyBorder(2, 0, 2, 0));
        
        // File menu
        fileMenu = new JMenu("File");
        styleMenu(fileMenu);
        
        newItem = createMenuItem("New", "N");
        openItem = createMenuItem("Open", "O");
        saveItem = createMenuItem("Save", "S");
        exitItem = createMenuItem("Exit", "X");
        
        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        
        // Edit menu
        editMenu = new JMenu("Edit");
        styleMenu(editMenu);
        
        cutItem = createMenuItem("Cut", "T");
        copyItem = createMenuItem("Copy", "C");
        pasteItem = createMenuItem("Paste", "P");
        selectAllItem = createMenuItem("Select All", "A");
        
        editMenu.add(cutItem);
        editMenu.add(copyItem);
        editMenu.add(pasteItem);
        editMenu.addSeparator();
        editMenu.add(selectAllItem);
        
        // Format menu
        formatMenu = new JMenu("Format");
        styleMenu(formatMenu);
        
        fontItem = createMenuItem("Font", "F");
        colorItem = createMenuItem("Text Color", "T");
        bgColorItem = createMenuItem("Background Color", "B");
        
        formatMenu.add(fontItem);
        formatMenu.add(colorItem);
        formatMenu.add(bgColorItem);
        
        // Help menu
        helpMenu = new JMenu("Help");
        styleMenu(helpMenu);
        
        aboutItem = createMenuItem("About", "A");
        helpMenu.add(aboutItem);
        
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(formatMenu);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    private void styleMenu(JMenu menu) {
        menu.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    }
    
    private JMenuItem createMenuItem(String text, String accelerator) {
        JMenuItem item = new JMenuItem(text);
        item.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        item.setAccelerator(KeyStroke.getKeyStroke(
            accelerator.charAt(0), 
            Toolkit.getDefaultToolkit().getMenuShortcutKeyMask()
        ));
        item.addActionListener(this);
        return item;
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        // File menu actions
        if (e.getSource() == newItem) {
            newFile();
        } else if (e.getSource() == openItem) {
            openFile();
        } else if (e.getSource() == saveItem) {
            saveFile();
        } else if (e.getSource() == exitItem) {
            exitApp();
        }
        // Edit menu actions
        else if (e.getSource() == cutItem) {
            textArea.cut();
        } else if (e.getSource() == copyItem) {
            textArea.copy();
        } else if (e.getSource() == pasteItem) {
            textArea.paste();
        } else if (e.getSource() == selectAllItem) {
            textArea.selectAll();
        }
        // Format menu actions
        else if (e.getSource() == fontItem) {
            chooseFont();
        } else if (e.getSource() == colorItem) {
            chooseColor();
        } else if (e.getSource() == bgColorItem) {
            chooseBgColor();
        }
        // Help menu actions
        else if (e.getSource() == aboutItem) {
            showAbout();
        }
    }
    
    private void newFile() {
        textArea.setText("");
        setTitle("Advanced Notepad");
        statusBar.setText(" New file created");
    }
    
    private void openFile() {
        int returnVal = fileChooser.showOpenDialog(this);
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                textArea.read(reader, null);
                setTitle("Advanced Notepad - " + file.getName());
                statusBar.setText(" " + file.getName() + " loaded");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error opening file", "Error", JOptionPane.ERROR_MESSAGE);
                statusBar.setText(" Error opening file");
            }
        }
    }
    
    private void saveFile() {
        int returnVal = fileChooser.showSaveDialog(this);
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            if (!file.getName().toLowerCase().endsWith(".txt")) {
                file = new File(file.getParentFile(), file.getName() + ".txt");
            }
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                textArea.write(writer);
                setTitle("Advanced Notepad - " + file.getName());
                statusBar.setText(" " + file.getName() + " saved");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error saving file", "Error", JOptionPane.ERROR_MESSAGE);
                statusBar.setText(" Error saving file");
            }
        }
    }
    
    private void exitApp() {
        System.exit(0);
    }
    
    private void chooseFont() {
        JFontChooser fontChooser = new JFontChooser();
        Font selectedFont = fontChooser.showDialog(this, "Choose Font", textArea.getFont());
        if (selectedFont != null) {
            textArea.setFont(selectedFont);
            statusBar.setText(" Font changed to " + selectedFont.getFontName());
        }
    }
    
    private void chooseColor() {
        Color selectedColor = JColorChooser.showDialog(this, "Choose Text Color", textArea.getForeground());
        if (selectedColor != null) {
            textArea.setForeground(selectedColor);
            statusBar.setText(" Text color changed");
        }
    }
    
    private void chooseBgColor() {
        Color selectedColor = JColorChooser.showDialog(this, "Choose Background Color", textArea.getBackground());
        if (selectedColor != null) {
            textArea.setBackground(selectedColor);
            statusBar.setText(" Background color changed");
        }
    }
    
    private void showAbout() {
        JOptionPane.showMessageDialog(this, 
            "<html><div style='text-align: center;'>" +
            "<h1>Advanced Notepad</h1>" +
            "<p>Version 1.0</p>" +
            "<p>Created by: T.H Hettige</p>" +
            "<p>Student ID: 16313</p>" +
            "</div></html>", 
            "About", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AdvancedNotepad());
    }
}

class JFontChooser extends JDialog {
    private JList<String> fontList;
    private JList<String> styleList;
    private JList<String> sizeList;
    private JButton okButton;
    private JButton cancelButton;
    private Font selectedFont;
    private JLabel previewLabel;
    
    public JFontChooser() {
        setModal(true);
        setTitle("Choose Font");
        setSize(500, 400);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(240, 240, 240));
        
        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.setBackground(new Color(240, 240, 240));
        add(mainPanel);
        
        // Font selection panel
        JPanel fontPanel = new JPanel(new GridLayout(1, 3, 10, 0));
        fontPanel.setBackground(new Color(240, 240, 240));
        
        // Available fonts
        String[] fonts = GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();
        fontList = new JList<>(fonts);
        fontList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        fontList.setSelectedIndex(0);
        JScrollPane fontScroll = new JScrollPane(fontList);
        fontScroll.setBorder(BorderFactory.createTitledBorder("Font"));
        fontPanel.add(fontScroll);
        
        // Font styles
        String[] styles = {"Plain", "Bold", "Italic", "Bold Italic"};
        styleList = new JList<>(styles);
        styleList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        styleList.setSelectedIndex(0);
        JScrollPane styleScroll = new JScrollPane(styleList);
        styleScroll.setBorder(BorderFactory.createTitledBorder("Style"));
        fontPanel.add(styleScroll);
        
        // Font sizes
        String[] sizes = {"8", "9", "10", "11", "12", "14", "16", "18", "20", "22", "24", "26", "28", "36", "48", "72"};
        sizeList = new JList<>(sizes);
        sizeList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        sizeList.setSelectedIndex(4); 
        JScrollPane sizeScroll = new JScrollPane(sizeList);
        sizeScroll.setBorder(BorderFactory.createTitledBorder("Size"));
        fontPanel.add(sizeScroll);
        
        mainPanel.add(fontPanel, BorderLayout.CENTER);
        
        // Preview panel
        JPanel previewPanel = new JPanel(new BorderLayout());
        previewPanel.setBorder(BorderFactory.createTitledBorder("Preview"));
        previewPanel.setBackground(Color.WHITE);
        previewLabel = new JLabel("AaBbYyZz 0123456789");
        previewLabel.setHorizontalAlignment(SwingConstants.CENTER);
        previewLabel.setFont(new Font("Serif", Font.PLAIN, 24));
        previewLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        previewPanel.add(previewLabel, BorderLayout.CENTER);
        mainPanel.add(previewPanel, BorderLayout.SOUTH);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(new Color(240, 240, 240));
        okButton = new JButton("OK");
        cancelButton = new JButton("Cancel");
        
        okButton.addActionListener(e -> {
            String fontName = fontList.getSelectedValue();
            int style = getStyleFromString(styleList.getSelectedValue());
            int size = Integer.parseInt(sizeList.getSelectedValue());
            selectedFont = new Font(fontName, style, size);
            dispose();
        });
        
        cancelButton.addActionListener(e -> {
            selectedFont = null;
            dispose();
        });
        
        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);
        mainPanel.add(buttonPanel, BorderLayout.NORTH);
        
        fontList.addListSelectionListener(e -> updatePreview());
        styleList.addListSelectionListener(e -> updatePreview());
        sizeList.addListSelectionListener(e -> updatePreview());
    }
    
    private void updatePreview() {
        String fontName = fontList.getSelectedValue();
        int style = getStyleFromString(styleList.getSelectedValue());
        int size = Integer.parseInt(sizeList.getSelectedValue());
        Font previewFont = new Font(fontName, style, size);
        previewLabel.setFont(previewFont);
    }
    
    private int getStyleFromString(String style) {
        if (style == null) return Font.PLAIN;
        switch (style) {
            case "Bold": return Font.BOLD;
            case "Italic": return Font.ITALIC;
            case "Bold Italic": return Font.BOLD | Font.ITALIC;
            default: return Font.PLAIN;
        }
    }
    
    public Font showDialog(Component parent, String title, Font initialFont) {
        setTitle(title);
        
        if (initialFont != null) {
            fontList.setSelectedValue(initialFont.getFamily(), true);
            
            String styleName = "Plain";
            if (initialFont.getStyle() == Font.BOLD) styleName = "Bold";
            else if (initialFont.getStyle() == Font.ITALIC) styleName = "Italic";
            else if (initialFont.getStyle() == (Font.BOLD | Font.ITALIC)) styleName = "Bold Italic";
            styleList.setSelectedValue(styleName, true);
            
            sizeList.setSelectedValue(String.valueOf(initialFont.getSize()), true);
        }
        
        updatePreview();
        setLocationRelativeTo(parent);
        setVisible(true);
        
        return selectedFont;
    }
}