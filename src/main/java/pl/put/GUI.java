package pl.put;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GUI {

    public static List<Object> ask(String text,
                                   Map<?, ?> options,
                                   boolean multiple) {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(new JLabel(text));

        ButtonGroup group = new ButtonGroup();

        List<JToggleButton> buttons = new ArrayList<>();
        List<Object> values = new ArrayList<>();

        for (Map.Entry<?, ?> option : options.entrySet()) {

            JToggleButton button;

            if (multiple) {
                button = new JCheckBox(option.getValue().toString());
            } else {
                button = new JRadioButton(option.getValue().toString());
                group.add(button);
            }

            buttons.add(button);
            values.add(option.getKey());
            panel.add(button);
        }

        while (true) {
            int result = JOptionPane.showConfirmDialog(
                    null,
                    panel,
                    "Question",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (result != JOptionPane.OK_OPTION) {
                return null;
            }

            List<Object> answers = new ArrayList<>();

            for (int i = 0; i < buttons.size(); i++) {
                if (buttons.get(i).isSelected()) {
                    answers.add(values.get(i));
                }
            }

            if (multiple || !answers.isEmpty()) {
                return answers;
            }

            JOptionPane.showMessageDialog(
                    null, "Select an answer."
            );
        }
    }

    public static void showDiagnosis(String text) {
        JOptionPane.showMessageDialog(
                null,
                text,
                "Diagnosis",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}