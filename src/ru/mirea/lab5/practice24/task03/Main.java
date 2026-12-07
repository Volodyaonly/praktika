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
        JMenuItem create = new JMenuItem("New");
        JMenuItem open = new JMenuItem("Open");
        JMenuItem save = new JMenuItem("Save");
        JMenuItem exit = new JMenuItem("Exit");
        create.addActionListener(e -> create());
        open.addActionListener(e -> open());
        save.addActionListener(e -> save());
        exit.addActionListener(e -> frame.dispose());
        file.add(create);
        file.add(open);
        file.add(save);
        file.add(exit);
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

    void create() {
        document = factory.CreateNew();
        path = null;
        area.setText(document.getText());
    }

    void open() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(frame) != JFileChooser.APPROVE_OPTION) return;
        try {
            Path selected = chooser.getSelectedFile().toPath();
            document = factory.CreateOpen(selected);
            path = selected;
            area.setText(document.getText());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
        }
    }

    void save() {
        Path selected = path;
        if (selected == null) {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showSaveDialog(frame) != JFileChooser.APPROVE_OPTION) return;
            selected = chooser.getSelectedFile().toPath();
        }
        try {
            document.setText(area.getText());
            document.save(selected);
            path = selected;
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
        }
    }
}
