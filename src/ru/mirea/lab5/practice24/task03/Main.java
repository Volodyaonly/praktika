package ru.mirea.lab5.practice24.task03;

import java.awt.BorderLayout;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        ICreateDocument factory = new CreateTextDocument();
        if (args.length > 0 && args[0].equals("--test")) {
            try {
                test(factory);
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
            return;
        }
        SwingUtilities.invokeLater(() -> new Editor(factory).show());
    }

    static void test(ICreateDocument factory) throws IOException {
        Path file = Files.createTempFile("document", ".txt");
        try {
            IDocument doc = factory.CreateNew();
            doc.setText("Привет");
            doc.save(file);
            IDocument opened = factory.CreateOpen(file);
            if (!opened.getText().equals("Привет")) throw new AssertionError("Ошибка чтения");
            if (!factory.CreateNew().getText().isEmpty()) throw new AssertionError("Ошибка New");
            System.out.println("Тесты редактора пройдены");
        } finally {
            Files.deleteIfExists(file);
        }
    }
}

interface IDocument {
    String getText();
    void setText(String text);
    void save(Path path) throws IOException;
}

interface ICreateDocument {
    IDocument CreateNew();
    IDocument CreateOpen(Path path) throws IOException;
}

class TextDocument implements IDocument {
    private String text = "";

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void save(Path path) throws IOException {
        Files.writeString(path, text);
    }
}

class CreateTextDocument implements ICreateDocument {
    public IDocument CreateNew() {
        return new TextDocument();
    }

    public IDocument CreateOpen(Path path) throws IOException {
        IDocument doc = CreateNew();
        doc.setText(Files.readString(path));
        return doc;
    }
}

// Каркас работает с интерфейсами, а не с классом TextDocument.
class Editor {
    private ICreateDocument factory;
    private IDocument document;
    private Path path;
    private JFrame frame = new JFrame("Редактор");
    private JTextArea area = new JTextArea();

    Editor(ICreateDocument factory) {
        this.factory = factory;
        document = factory.CreateNew();
        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("File");
        String[] commands = {"New", "Open", "Save", "Exit"};
        for (String command : commands) {
            JMenuItem item = new JMenuItem(command);
            item.addActionListener(event -> execute(command));
            file.add(item);
        }
        bar.add(file);
        frame.setJMenuBar(bar);
        frame.add(new JScrollPane(area), BorderLayout.CENTER);
        frame.setSize(500, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
    }

    void show() {
        frame.setVisible(true);
    }

    private void execute(String command) {
        switch (command) {
            case "New": create(); break;
            case "Open": open(); break;
            case "Save": save(); break;
            case "Exit": frame.dispose(); break;
        }
    }

    private Path chooseFile(boolean save) {
        JFileChooser chooser = new JFileChooser();
        int result;
        if (save) result = chooser.showSaveDialog(frame);
        else result = chooser.showOpenDialog(frame);
        if (result != JFileChooser.APPROVE_OPTION) return null;
        return chooser.getSelectedFile().toPath();
    }

    void create() {
        document = factory.CreateNew();
        path = null;
        area.setText(document.getText());
    }

    void open() {
        Path selected = chooseFile(false);
        if (selected == null) return;
        try {
            document = factory.CreateOpen(selected);
            path = selected;
            area.setText(document.getText());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
        }
    }

    void save() {
        Path selected = path;
        if (selected == null) selected = chooseFile(true);
        if (selected == null) return;
        try {
            document.setText(area.getText());
            document.save(selected);
            path = selected;
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
        }
    }
}
