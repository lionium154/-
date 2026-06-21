import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InsuranceSimulationApp extends JFrame {
    private InsuranceCompany company;

    private final int maxMonths = 24;
    private boolean running;

    private JLabel infoLabel;
    private JTextArea statsText;

    private JButton startButton;
    private JButton stopButton;
    private JButton stepButton;
    private JButton resetButton;

    private JTextField capitalField;
    private JTextField taxField;

    private Map<String, Map<String, JTextField>> insuranceFields;

    private Timer simulationTimer;

    public InsuranceSimulationApp() {
        this.company = new InsuranceCompany();
        this.running = false;
        this.insuranceFields = new HashMap<>();

        setTitle("Модель управления страховой компанией");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createWidgets();
        updateDisplay();
    }

    private void createWidgets() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel topPanel = createInfoPanel();
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 10, 10));

        JPanel leftPanel = new JPanel(new BorderLayout(10, 10));
        leftPanel.add(createSettingsPanel(), BorderLayout.NORTH);
        leftPanel.add(createInsurancePanel(), BorderLayout.CENTER);

        JPanel rightPanel = createStatsPanel();

        centerPanel.add(leftPanel);
        centerPanel.add(rightPanel);

        JPanel controlPanel = createControlPanel();

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(controlPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JPanel createInfoPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Состояние компании"));

        infoLabel = new JLabel();
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        panel.add(infoLabel, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createSettingsPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 3, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Настройки"));

        panel.add(new JLabel("Начальный капитал:"));
        capitalField = new JTextField(String.valueOf(company.getInitialCapital()));
        panel.add(capitalField);

        JButton applyCapitalButton = new JButton("Применить");
        applyCapitalButton.addActionListener(e -> applyCapital());
        panel.add(applyCapitalButton);

        panel.add(new JLabel("Налоговая ставка (%):"));
        taxField = new JTextField(String.valueOf(company.getTaxRate() * 100));
        panel.add(taxField);

        JButton applyTaxButton = new JButton("Применить");
        applyTaxButton.addActionListener(e -> applyTax());
        panel.add(applyTaxButton);

        return panel;
    }

    private JPanel createInsurancePanel() {
        JPanel wrapperPanel = new JPanel(new BorderLayout());
        wrapperPanel.setBorder(BorderFactory.createTitledBorder("Управление страховками"));

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        for (Map.Entry<String, InsuranceType> entry : company.getInsuranceTypes().entrySet()) {
            String key = entry.getKey();
            InsuranceType insurance = entry.getValue();

            JPanel insurancePanel = new JPanel(new GridLayout(6, 2, 5, 5));
            insurancePanel.setBorder(BorderFactory.createTitledBorder(insurance.getName()));

            Map<String, JTextField> fields = new HashMap<>();

            JTextField paymentField = new JTextField(String.valueOf(insurance.getMonthlyPayment()));
            JTextField durationField = new JTextField(String.valueOf(insurance.getDurationMonths()));
            JTextField compensationField = new JTextField(String.valueOf(insurance.getMaxCompensation()));
            JTextField franchiseField = new JTextField(String.valueOf(insurance.getFranchise()));
            JTextField demandField = new JTextField(String.valueOf(insurance.getBaseDemand()));

            fields.put("payment", paymentField);
            fields.put("duration", durationField);
            fields.put("compensation", compensationField);
            fields.put("franchise", franchiseField);
            fields.put("demand", demandField);

            insuranceFields.put(key, fields);

            insurancePanel.add(new JLabel("Месячный взнос:"));
            insurancePanel.add(paymentField);

            insurancePanel.add(new JLabel("Срок договора, мес.:"));
            insurancePanel.add(durationField);

            insurancePanel.add(new JLabel("Макс. возмещение:"));
            insurancePanel.add(compensationField);

            insurancePanel.add(new JLabel("Франшиза:"));
            insurancePanel.add(franchiseField);

            insurancePanel.add(new JLabel("Базовый спрос:"));
            insurancePanel.add(demandField);

            JButton applyButton = new JButton("Применить");
            applyButton.addActionListener(e -> applyChanges(key));

            insurancePanel.add(new JLabel());
            insurancePanel.add(applyButton);

            panel.add(insurancePanel);
        }

        JScrollPane scrollPane = new JScrollPane(panel);
        wrapperPanel.add(scrollPane, BorderLayout.CENTER);

        return wrapperPanel;
    }

    private JPanel createStatsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Подробная статистика"));

        statsText = new JTextArea();
        statsText.setEditable(false);
        statsText.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(statsText);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createControlPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        startButton = new JButton("Запустить симуляцию");
        stepButton = new JButton("Следующий месяц");
        stopButton = new JButton("Остановить");
        resetButton = new JButton("Сброс");

        stopButton.setEnabled(false);

        startButton.addActionListener(e -> startSimulation());
        stepButton.addActionListener(e -> nextMonth());
        stopButton.addActionListener(e -> stopSimulation());
        resetButton.addActionListener(e -> resetSimulation());

        panel.add(startButton);
        panel.add(stepButton);
        panel.add(stopButton);
        panel.add(resetButton);

        return panel;
    }

    private void applyCapital() {
        try {
            double newCapital = Double.parseDouble(capitalField.getText());

            if (company.setInitialCapital(newCapital)) {
                updateDisplay();
                JOptionPane.showMessageDialog(
                        this,
                        "Начальный капитал установлен: " + String.format("%,.0f", newCapital) + " у.е."
                );
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Начальный капитал можно изменить только до начала симуляции!",
                        "Ошибка",
                        JOptionPane.WARNING_MESSAGE
                );
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Введите корректное число.");
        }
    }

    private void applyTax() {
        try {
            double taxRate = Double.parseDouble(taxField.getText()) / 100.0;
            company.setTaxRate(taxRate);

            JOptionPane.showMessageDialog(
                    this,
                    "Налоговая ставка установлена: " + String.format("%.1f", taxRate * 100) + "%"
            );
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Введите корректное значение налоговой ставки.");
        }
    }

    private void applyChanges(String insuranceKey) {
        try {
            InsuranceType insurance = company.getInsuranceTypes().get(insuranceKey);
            Map<String, JTextField> fields = insuranceFields.get(insuranceKey);

            insurance.setMonthlyPayment(Double.parseDouble(fields.get("payment").getText()));
            insurance.setDurationMonths(Integer.parseInt(fields.get("duration").getText()));
            insurance.setMaxCompensation(Double.parseDouble(fields.get("compensation").getText()));
            insurance.setFranchise(Double.parseDouble(fields.get("franchise").getText()));
            insurance.setBaseDemand(Integer.parseInt(fields.get("demand").getText()));

            updateDisplay();

            JOptionPane.showMessageDialog(
                    this,
                    "Параметры страховки \"" + insurance.getName() + "\" обновлены."
            );
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Проверьте корректность введенных данных.");
        }
    }

    private void updateDisplay() {
        String status = company.isBankrupt() ? "БАНКРОТ" : "Активна";

        String info = String.format(
                "Месяц: %d/%d | Капитал: %,.0f у.е. | Статус: %s",
                company.getMonth(),
                maxMonths,
                company.getCapital(),
                status
        );

        infoLabel.setText(info);

        StringBuilder stats = new StringBuilder();

        stats.append("============================================================\n");
        stats.append("           ТЕКУЩЕЕ СОСТОЯНИЕ КОМПАНИИ\n");
        stats.append("============================================================\n");

        stats.append(String.format("Начальный капитал: %,.0f у.е.\n", company.getInitialCapital()));
        stats.append(String.format("Текущий капитал:   %,.0f у.е.\n", company.getCapital()));
        stats.append(String.format("Изменение:         %,.0f у.е.\n", company.getCapital() - company.getInitialCapital()));
        stats.append(String.format("Месяц:             %d\n", company.getMonth()));
        stats.append(String.format("Налоговая ставка:  %.1f%%\n\n", company.getTaxRate() * 100));

        stats.append("============================================================\n");
        stats.append("                   СТРАХОВКИ\n");
        stats.append("============================================================\n");

        for (InsuranceType insurance : company.getInsuranceTypes().values()) {
            int demand = insurance.calculateDemand();

            stats.append(insurance.getName()).append(":\n");
            stats.append(String.format("  Месячный взнос:     %.0f у.е.\n", insurance.getMonthlyPayment()));
            stats.append(String.format("  Срок договора:      %d мес.\n", insurance.getDurationMonths()));
            stats.append(String.format("  Общая стоимость:    %.0f у.е.\n", insurance.getTotalCost()));
            stats.append(String.format("  Макс. возмещение:   %,.0f у.е.\n", insurance.getMaxCompensation()));
            stats.append(String.format("  Франшиза:           %,.0f у.е.\n", insurance.getFranchise()));
            stats.append(String.format("  Базовый спрос:      %d чел.\n", insurance.getBaseDemand()));
            stats.append(String.format("  Текущий спрос:      %d чел.\n", demand));
            stats.append(String.format("  Активные полисы:    %d\n", insurance.getActivePolicies()));
            stats.append(String.format("  Случаев в месяце:   %d\n", insurance.getCasesThisMonth()));
            stats.append(String.format("  Выплат в месяце:    %,.0f у.е.\n", insurance.getPayoutsThisMonth()));
            stats.append(String.format("  Доходов в месяце:   %,.0f у.е.\n\n", insurance.getIncomeThisMonth()));
        }

        List<MonthData> history = company.getHistory();

        if (!history.isEmpty()) {
            stats.append("============================================================\n");
            stats.append("       ДЕТАЛЬНАЯ ИСТОРИЯ, ПОСЛЕДНИЕ 5 МЕСЯЦЕВ\n");
            stats.append("============================================================\n");

            int startIndex = Math.max(0, history.size() - 5);

            for (int i = startIndex; i < history.size(); i++) {
                MonthData data = history.get(i);

                stats.append(String.format("\n--- МЕСЯЦ %d ---\n", data.getMonth()));
                stats.append(String.format("Капитал до операций:  %,.0f у.е.\n", data.getCapitalBefore()));
                stats.append(String.format("Капитал после:        %,.0f у.е.\n", data.getCapitalAfter()));
                stats.append(String.format("Изменение капитала:   %,.0f у.е.\n\n", data.getCapitalChange()));

                stats.append("РАСХОДЫ:\n");
                stats.append(String.format("  Налог государству:  %,.0f у.е.\n", data.getTax()));

                double totalPayouts = 0;

                for (InsuranceDetail detail : data.getInsuranceDetails().values()) {
                    if (detail.getPayouts() > 0) {
                        stats.append(String.format(
                                "  %s, выплаты: %,.0f у.е.\n",
                                detail.getName(),
                                detail.getPayouts()
                        ));

                        totalPayouts += detail.getPayouts();
                    }
                }

                stats.append(String.format("  Итого выплат:       %,.0f у.е.\n", totalPayouts));
                stats.append(String.format("  ВСЕГО РАСХОДОВ:     %,.0f у.е.\n\n", data.getTax() + totalPayouts));

                stats.append("ДОХОДЫ:\n");

                double totalIncome = 0;

                for (InsuranceDetail detail : data.getInsuranceDetails().values()) {
                    if (detail.getIncome() > 0) {
                        stats.append(String.format(
                                "  %s, %d полисов: %,.0f у.е.\n",
                                detail.getName(),
                                detail.getSold(),
                                detail.getIncome()
                        ));

                        totalIncome += detail.getIncome();
                    }
                }

                stats.append(String.format("  ВСЕГО ДОХОДОВ:      %,.0f у.е.\n\n", totalIncome));
                stats.append(String.format("РЕЗУЛЬТАТ МЕСЯЦА:     %,.0f у.е.\n", data.getCapitalChange()));
                stats.append("----------------------------------------\n");
            }
        }

        statsText.setText(stats.toString());
    }

    private void nextMonth() {
        if (company.isBankrupt()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Компания обанкротилась. Игра окончена.",
                    "Банкротство",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (company.getMonth() >= maxMonths) {
            JOptionPane.showMessageDialog(
                    this,
                    "Достигнут максимальный срок симуляции.",
                    "Завершение",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        MonthData data = company.simulateMonth();

        if (data != null) {
            if (data.isBankrupt()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Компания обанкротилась в месяце " + data.getMonth()
                                + ".\nНедостаточно средств для выплат: "
                                + String.format("%,.0f", data.getTotalPayouts()) + " у.е.",
                        "Банкротство",
                        JOptionPane.ERROR_MESSAGE
                );
            }

            updateDisplay();
        }
    }

    private void startSimulation() {
        running = true;

        startButton.setEnabled(false);
        stopButton.setEnabled(true);

        simulationTimer = new Timer(1000, e -> {
            if (!running || company.isBankrupt() || company.getMonth() >= maxMonths) {
                stopSimulation();
                return;
            }

            nextMonth();
        });

        simulationTimer.start();
    }

    private void stopSimulation() {
        running = false;

        if (simulationTimer != null) {
            simulationTimer.stop();
        }

        startButton.setEnabled(true);
        stopButton.setEnabled(false);
    }

    private void resetSimulation() {
        stopSimulation();

        try {
            double initialCapital = Double.parseDouble(capitalField.getText());
            double taxRate = Double.parseDouble(taxField.getText()) / 100.0;

            company = new InsuranceCompany(initialCapital, taxRate);

            for (Map.Entry<String, InsuranceType> entry : company.getInsuranceTypes().entrySet()) {
                String key = entry.getKey();
                InsuranceType insurance = entry.getValue();

                Map<String, JTextField> fields = insuranceFields.get(key);

                if (fields != null) {
                    fields.get("payment").setText(String.valueOf(insurance.getMonthlyPayment()));
                    fields.get("duration").setText(String.valueOf(insurance.getDurationMonths()));
                    fields.get("compensation").setText(String.valueOf(insurance.getMaxCompensation()));
                    fields.get("franchise").setText(String.valueOf(insurance.getFranchise()));
                    fields.get("demand").setText(String.valueOf(insurance.getBaseDemand()));
                }
            }

            updateDisplay();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Проверьте корректность начального капитала и налоговой ставки.");
        }
    }
}