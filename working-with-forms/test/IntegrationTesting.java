import org.junit.jupiter.api.*;
import javax.swing.*;

public class IntegrationTesting {

    private EmployeeRegistrationSystem app;

    @BeforeEach
    void setUp() {
        app = new EmployeeRegistrationSystem();
        app.setVisible(true);
    }

    @Test
    void testFullFormSubmission() {
        app.fullNameField.setText("Bob Marley");
        app.emailField.setText("bob@mail.com");
        app.passwordField.setText("secure123");

        app.departmentBox.setSelectedItem("IT");

        // Simulate button click
        for (java.awt.Component c : app.getContentPane().getComponents()) {
            if (c instanceof JPanel) {
                for (java.awt.Component btn : ((JPanel) c).getComponents()) {
                    if (btn instanceof JButton && ((JButton) btn).getText().equals("Submit")) {
                        ((JButton) btn).doClick();
                    }
                }
            }
        }

        // If no exception occurs → success
        Assertions.assertTrue(true);
    }

    @AfterEach
    void tearDown() {
        app.dispose();
    }
}

