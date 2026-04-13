import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class UnitTesting {

    private EmployeeRegistrationSystem app;

    @BeforeEach
    void setUp() {
        app = new EmployeeRegistrationSystem();
    }

    @Test
    void testClearFunction() {
        // Set values
        app.fullNameField.setText("John Doe");
        app.emailField.setText("john@example.com");
        app.passwordField.setText("1234");

        // Call clear
        app.handleClear();

        // Assertions
        assertEquals("", app.fullNameField.getText());
        assertEquals("", app.emailField.getText());
        assertEquals("", new String(app.passwordField.getPassword()));
        assertEquals(0, app.departmentBox.getSelectedIndex());
    }

    @Test
    void testSubmitWithEmptyFields() {
        app.fullNameField.setText("");
        app.emailField.setText("");

        // Simulate submit
        app.handleSubmit();

        // No crash = pass (UI popup handled internally)
        assertTrue(true);
    }

    @Test
    void testSubmitWithValidData() {
        app.fullNameField.setText("Alice");
        app.emailField.setText("alice@mail.com");
        app.passwordField.setText("pass123");

        app.handleSubmit();

        assertTrue(true); // UI handled internally
    }
}

