package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class AdminLogoutServletTest {

    @Mock
    private HttpServletRequest req;

    @Mock
    private HttpServletResponse resp;

    @Mock
    private HttpSession session;

    private AdminLogoutServlet servlet;

    @BeforeEach
    public void setup() {
        servlet = new AdminLogoutServlet();
        when(req.getSession()).thenReturn(session);
    }

    @Test
    public void testDoGet_ExistingSession() throws ServletException, IOException {
        // Arrange
        when(session.getAttribute("adminObj")).thenReturn("adminObjValue");

        // Act
        servlet.doGet(req, resp);

        // Assert
        verify(session).removeAttribute("adminObj");
        verify(session).setAttribute(anyString(), "Admin Logout Successfully");
        verify(resp).redirect("admin_login.jsp");
    }

    @Test
    public void testDoGet_NullSession() throws ServletException, IOException {
        // Arrange
        when(req.getSession()).thenReturn(null);

        // Act and Assert
        assertThrows(NullPointerException.class, () -> servlet.doGet(req, resp));
    }

    @Test
    public void testDoGet_NoAdminObj() throws ServletException, IOException {
        // Arrange
        when(session.getAttribute("adminObj")).thenReturn(null);

        // Act
        servlet.doGet(req, resp);

        // Assert
        verify(session).removeAttribute("adminObj");
        verify(session).setAttribute(anyString(), "Admin Logout Successfully");
        verify(resp).redirect("admin_login.jsp");
    }

    @Test
    public void testDoGet_NoRedirect() throws ServletException, IOException {
        // Arrange
        when(session.getAttribute("adminObj")).thenReturn("adminObjValue");
        when(resp.sendRedirect(anyString())).thenThrow(IOException.class);

        // Act and Assert
        assertThrows(IOException.class, () -> servlet.doGet(req, resp));
    }
}