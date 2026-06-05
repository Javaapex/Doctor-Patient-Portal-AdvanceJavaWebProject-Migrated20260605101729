package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Doctor;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DoctorEditProfileServletTest {

    @Mock
    private HttpServletRequest req;

    @Mock
    private HttpServletResponse resp;

    @Mock
    private HttpSession session;

    @Mock
    private DoctorDAO docDAO;

    @Mock
    private DBConnection dbConnection;

    @InjectMocks
    private DoctorEditProfileServlet servlet;

    @BeforeEach
    public void setup() {
        when(req.getParameter("fullName")).thenReturn("John Doe");
        when(req.getParameter("dateOfBirth")).thenReturn("1990-01-01");
        when(req.getParameter("qualification")).thenReturn("MD");
        when(req.getParameter("specialist")).thenReturn("Cardiologist");
        when(req.getParameter("email")).thenReturn("john.doe@example.com");
        when(req.getParameter("phone")).thenReturn("1234567890");
        when(req.getParameter("doctorId")).thenReturn("1");
    }

    @Test
    public void testDoPost_SuccesfulUpdate() throws ServletException, IOException {
        // Arrange
        when(docDAO.editDoctorProfile(any(Doctor.class))).thenReturn(true);
        when(docDAO.getDoctorById(anyInt())).thenReturn(new Doctor(1, "John Doe", "1990-01-01", "MD", "Cardiologist", "john.doe@example.com", "1234567890", ""));

        // Act
        servlet.doPost(req, resp);

        // Assert
        verify(session).setAttribute("successMsgForD", "Doctor update Successfully");
        verify(session).setAttribute("doctorObj", new Doctor(1, "John Doe", "1990-01-01", "MD", "Cardiologist", "john.doe@example.com", "1234567890", ""));
        verify(resp).sendRedirect("doctor/edit_profile.jsp");
    }

    @Test
    public void testDoPost_UnsuccessfulUpdate() throws ServletException, IOException {
        // Arrange
        when(docDAO.editDoctorProfile(any(Doctor.class))).thenReturn(false);

        // Act
        servlet.doPost(req, resp);

        // Assert
        verify(session).setAttribute("errorMsgForD", "Something went wrong on server!");
        verify(resp).sendRedirect("doctor/edit_profile.jsp");
    }

    @Test
    public void testDoPost_NullDoctorId() throws ServletException, IOException {
        // Arrange
        when(req.getParameter("doctorId")).thenReturn(null);

        // Act and Assert
        assertThrows(NumberFormatException.class, () -> servlet.doPost(req, resp));
    }

    @Test
    public void testDoPost_EmptyDoctorId() throws ServletException, IOException {
        // Arrange
        when(req.getParameter("doctorId")).thenReturn("");

        // Act and Assert
        assertThrows(NumberFormatException.class, () -> servlet.doPost(req, resp));
    }

    @Test
    public void testDoPost_NullDoctorName() throws ServletException, IOException {
        // Arrange
        when(req.getParameter("fullName")).thenReturn(null);

        // Act and Assert
        assertThrows(NullPointerException.class, () -> servlet.doPost(req, resp));
    }

    @Test
    public void testDoPost_EmptyDoctorName() throws ServletException, IOException {
        // Arrange
        when(req.getParameter("fullName")).thenReturn("");

        // Act and Assert
        assertThrows(NullPointerException.class, () -> servlet.doPost(req, resp));
    }
}