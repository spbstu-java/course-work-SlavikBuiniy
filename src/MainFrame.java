import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.nio.file.Files;

public class MainFrame extends JFrame {
    private JComboBox<String> labSelector;
    private JPanel contentPanel;
    private JTextArea outputArea;
    private JButton executeButton;

    private JTextField inputTextField;
    private JLabel dictionaryPathLabel;
    private JLabel textFilePathLabel;
    private String currentDictionaryPath = "dictionary.txt";

    private JTextField commandInput;

    private JTextField[] lab4Inputs;

    public MainFrame() {
        initializeUI();
        setupEventHandlers();
    }

    private void initializeUI() {
        setTitle("Курсовой проект - Лабораторные работы");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 0, 5));
        topPanel.add(new JLabel("Выберите лабораторную работу:"));
        labSelector = new JComboBox<>(new String[]{
                "Лабораторная 1",
                "Лабораторная 2",
                "Лабораторная 3",
                "Лабораторная 4"
        });
        labSelector.setPreferredSize(new Dimension(200, 25));
        topPanel.add(labSelector);

        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));

        outputArea = new JTextArea(20, 60);
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        outputArea.setMargin(new Insets(3, 3, 3, 3));

        JScrollPane outputScrollPane = new JScrollPane(outputArea);
        outputScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        outputScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        outputScrollPane.setBorder(BorderFactory.createTitledBorder("Вывод программы"));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 5, 5, 5));
        executeButton = new JButton("Выполнить");
        executeButton.setPreferredSize(new Dimension(100, 25));
        buttonPanel.add(executeButton);

        JButton clearButton = new JButton("Очистить вывод");
        clearButton.setPreferredSize(new Dimension(120, 25));
        clearButton.addActionListener(e -> outputArea.setText(""));
        buttonPanel.add(clearButton);

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        splitPane.setTopComponent(contentPanel);
        splitPane.setBottomComponent(outputScrollPane);
        splitPane.setDividerLocation(120);
        splitPane.setResizeWeight(0.2);
        splitPane.setBorder(BorderFactory.createEmptyBorder());

        add(topPanel, BorderLayout.NORTH);
        add(splitPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);

        showLab1Interface();
    }

    private void setupEventHandlers() {
        labSelector.addActionListener(e -> {
            int selectedIndex = labSelector.getSelectedIndex();
            switch (selectedIndex) {
                case 0: showLab1Interface(); break;
                case 1: showLab2Interface(); break;
                case 2: showLab3Interface(); break;
                case 3: showLab4Interface(); break;
            }
        });

        executeButton.addActionListener(e -> executeCurrentLab());
    }

    private void showLab1Interface() {
        contentPanel.removeAll();
        Lab1Strategy.resetGame();
        outputArea.setText("");

        executeButton.setEnabled(false);

        JPanel controlPanel = new JPanel(new BorderLayout());
        controlPanel.setBorder(BorderFactory.createEmptyBorder());

        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.setBorder(BorderFactory.createEmptyBorder(2, 0, 2, 0));
        inputPanel.add(new JLabel("Введите команду:"), BorderLayout.WEST);

        commandInput = new JTextField();
        commandInput.addActionListener(e -> {
            String command = commandInput.getText().trim();
            if (!command.isEmpty()) {
                processLab1Command(command);
                commandInput.setText("");
            }
        });

        inputPanel.add(commandInput, BorderLayout.CENTER);

        JPanel quickButtonsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        quickButtonsPanel.setBorder(BorderFactory.createEmptyBorder(2, 0, 2, 0));

        String[] quickCommands = {"1", "2", "3", "4"};
        String[] quickLabels = {"Пешком", "На коне", "Лететь", "Движение"};

        for (int i = 0; i < quickCommands.length; i++) {
            JButton quickButton = new JButton(quickLabels[i]);
            quickButton.setMargin(new Insets(2, 5, 2, 5));
            final String command = quickCommands[i];
            quickButton.addActionListener(e -> {
                processLab1Command(command);
                commandInput.setText("");
            });
            quickButtonsPanel.add(quickButton);
        }

        controlPanel.add(inputPanel, BorderLayout.NORTH);
        controlPanel.add(quickButtonsPanel, BorderLayout.CENTER);

        contentPanel.add(controlPanel, BorderLayout.NORTH);
        contentPanel.revalidate();
        contentPanel.repaint();

        String initialOutput = Lab1Strategy.execute("");
        outputArea.append(initialOutput);

        outputArea.setCaretPosition(outputArea.getDocument().getLength());
        commandInput.requestFocusInWindow();
    }

    private void processLab1Command(String command) {
        outputArea.append(command + "\n");

        String result = Lab1Strategy.executeSingleCommand(command);
        outputArea.append(result);

        outputArea.setCaretPosition(outputArea.getDocument().getLength());
    }

    private void showLab2Interface() {
        outputArea.setText("");

        executeButton.setEnabled(false);

        contentPanel.removeAll();

        executeLab2();
    }

    private void showLab3Interface() {
        outputArea.setText("");

        executeButton.setEnabled(true);

        contentPanel.removeAll();

        JPanel controlPanel = new JPanel(new GridLayout(4, 2, 3, 3));
        controlPanel.setBorder(BorderFactory.createEmptyBorder());

        inputTextField = new JTextField();
        inputTextField.setText("look forward to open the window");
        JButton selectDictionaryButton = new JButton("Выбрать файл словаря");
        JButton selectTextFileButton = new JButton("Выбрать файл с текстом");
        dictionaryPathLabel = new JLabel("dictionary.txt");
        textFilePathLabel = new JLabel("Не выбран");

        selectDictionaryButton.addActionListener(e -> selectDictionaryFile());
        selectTextFileButton.addActionListener(e -> selectTextFile());

        controlPanel.add(new JLabel("Ручной ввод текста:"));
        controlPanel.add(inputTextField);
        controlPanel.add(new JLabel("Файл словаря:"));
        controlPanel.add(dictionaryPathLabel);
        controlPanel.add(new JLabel("Файл с текстом:"));
        controlPanel.add(textFilePathLabel);
        controlPanel.add(selectDictionaryButton);
        controlPanel.add(selectTextFileButton);

        contentPanel.add(controlPanel, BorderLayout.NORTH);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void showLab4Interface() {
        outputArea.setText("");

        executeButton.setEnabled(true);

        contentPanel.removeAll();

        JPanel controlPanel = new JPanel(new GridLayout(7, 2, 3, 3));
        controlPanel.setBorder(BorderFactory.createEmptyBorder());

        // Создаем поля ввода для каждого метода
        lab4Inputs = new JTextField[6];

        String[] labels = {
                "1. Числа для среднего:",
                "2. Строки для трансформации:",
                "3. Числа для уникальных квадратов:",
                "4. Элементы для последнего элемента:",
                "5. Числа для суммы четных:",
                "6. Строки для карты:"
        };

        String[] examples = {
                "1, 2, 3, 4, 5",
                "lower, case, text",
                "3, 4, 4, 5, 6, 7, 7",
                "first, mid, last",
                "4, 6, 8, 3, 5, 7",
                "aelement, bto, cmap"
        };

        for (int i = 0; i < 6; i++) {
            JLabel label = new JLabel(labels[i]);
            label.setPreferredSize(new Dimension(180, 20));
            controlPanel.add(label);

            lab4Inputs[i] = new JTextField(examples[i]);
            lab4Inputs[i].setPreferredSize(new Dimension(200, 20));
            controlPanel.add(lab4Inputs[i]);
        }

        JScrollPane scrollPane = new JScrollPane(controlPanel);
        scrollPane.setPreferredSize(new Dimension(600, 180));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        contentPanel.add(scrollPane, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void executeCurrentLab() {
        int selectedIndex = labSelector.getSelectedIndex();

        switch (selectedIndex) {
            case 2: executeLab3(); break;
            case 3: executeLab4(); break;
        }
        outputArea.setCaretPosition(0);
    }

    private void executeLab2() {
        String result = Lab2Annotation.execute();
        outputArea.append(result);
        outputArea.setCaretPosition(0);
    }

    private void executeLab3() {
        String inputText = inputTextField.getText().trim();

        if (inputText.isEmpty()) {
            outputArea.append("ОШИБКА: Введите текст для перевода!\n");
            return;
        }

        String result = Lab3Translator.translateText(currentDictionaryPath, inputText);
        if (result.startsWith("Перевод: ")) {
            outputArea.append(result + "\n");
        } else {
            outputArea.append("Перевод: " + result + "\n");
        }
    }

    private void executeLab4() {
        for (int i = 0; i < lab4Inputs.length; i++) {
            if (lab4Inputs[i].getText().trim().isEmpty()) {
                outputArea.append("ОШИБКА: Заполните все поля ввода!\n");
                return;
            }
        }

        String result = Lab4Streams.execute(
                lab4Inputs[0].getText().trim(),
                lab4Inputs[1].getText().trim(),
                lab4Inputs[2].getText().trim(),
                lab4Inputs[3].getText().trim(),
                lab4Inputs[4].getText().trim(),
                lab4Inputs[5].getText().trim()
        );

        outputArea.append(result);
    }

    private void selectDictionaryFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Выберите файл словаря");

        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            currentDictionaryPath = selectedFile.getAbsolutePath();
            dictionaryPathLabel.setText(selectedFile.getName());
        }
    }

    private void selectTextFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Выберите файл с текстом для перевода");

        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            String currentTextFilePath = selectedFile.getAbsolutePath();
            textFilePathLabel.setText(selectedFile.getName());

            try {
                String fileContent = new String(Files.readAllBytes(selectedFile.toPath()));
                inputTextField.setText(fileContent.trim());
                outputArea.append("Текст из файла загружен в поле ввода: " + selectedFile.getName() + "\n");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this,
                        "Ошибка чтения файла: " + e.getMessage(),
                        "Ошибка",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}