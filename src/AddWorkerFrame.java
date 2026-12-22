import javax.swing.*;
import java.awt.*;

public class AddWorkerFrame extends JFrame {
    private final JTextField idField = new JTextField();
    private final JTextField firstNameField = new JTextField();
    private final JTextField lastNameField = new JTextField();
    private final JSpinner salarySpinner = new JSpinner(new SpinnerNumberModel(3000, 3000, 10000, 1000));
    private final JComboBox<String> specialtyBox =
            new JComboBox<>(new String[]{"Analysis", "Programmer", "QA", "Manager"});
    private final JCheckBox academicBox = new JCheckBox();
    private final JTextField elementaryField = new JTextField();
    private final JTextField highSchoolField = new JTextField();

    public AddWorkerFrame() {
        super("Add Worker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("Fill in the worker information");
        title.setFont(new Font("Dialog", Font.BOLD, 16));

        JPanel form = new JPanel(new GridLayout(0, 2, 5, 5));
        addRow(form, "ID:", idField);
        addRow(form, "First Name:", firstNameField);
        addRow(form, "Last Name:", lastNameField);
        addRow(form, "Salary", salarySpinner);
        addRow(form, "Specialty:", specialtyBox);
        addRow(form, "Academic Education:", academicBox);
        addRow(form, "Elementary School:", elementaryField);
        addRow(form, "High School:", highSchoolField);

        JButton menuButton = new JButton("Menu"); // התרגיל לא מגדיר מה הכפתור עושה
        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> saveWorker());
        form.add(menuButton);
        form.add(saveButton);

        add(title, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);

        setSize(470, 350);
        setLocationRelativeTo(null);
    }

    private void addRow(JPanel panel, String text, JComponent field) {
        panel.add(new JLabel(text));
        panel.add(field);
    }

    private void saveWorker() {
        Worker w = new Worker(
                idField.getText(),
                firstNameField.getText(),
                lastNameField.getText(),
                (Integer) salarySpinner.getValue(),
                (String) specialtyBox.getSelectedItem(),
                academicBox.isSelected(),
                elementaryField.getText(),
                highSchoolField.getText());

        WorkerManager.getInstance().addWorker(w);
        JOptionPane.showMessageDialog(this, "The worker was saved");
    }
}
