package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DoctorLogoutServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private HttpSession session;

    @InjectMocks
    private DoctorLogoutServlet doctorLogoutServlet;

    @BeforeEach
    void setup() {
        when(request.getSession()).thenReturn(session);
    }

    @Test
    void testDoGet_DoctorLogout() throws ServletException, IOException {
        // Given
        when(session.getAttribute("doctorObj")).thenReturn(null);

        // When
        doctorLogoutServlet.doGet(request, response);

        // Then
        verify(session).removeAttribute("doctorObj");
        verify(session).setAttribute(anyString(), anyString());
        verify(response).sendRedirect("doctor_login.jsp");
    }

    @Test
    void testDoGet_DoctorLogout_SessionAttribute() throws ServletException, IOException {
        // Given
        when(session.getAttribute("doctorObj")).thenReturn("doctorObj");

        // When
        doctorLogoutServlet.doGet(request, response);

        // Then
        verify(session).removeAttribute("doctorObj");
        verify(session).setAttribute(anyString(), anyString());
        verify(response).sendRedirect("doctor_login.jsp");
    }

    @Test
    void testDoGet_DoctorLogout_IOException() {
        // Given
        when(session.getAttribute("doctorObj")).thenReturn(null);
        doThrow(IOException.class).when(response).sendRedirect(anyString());

        // When
        assertThrows(IOException.class, () -> doctorLogoutServlet.doGet(request, response));

        // Then
        verify(session).removeAttribute("doctorObj");
        verify(session).setAttribute(anyString(), anyString());
        verify(response).sendRedirect("doctor_login.jsp");
    }
}