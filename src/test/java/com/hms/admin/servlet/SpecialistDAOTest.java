package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.entity.Specialist;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SpecialistDAOTest {

    @Mock
    private Connection conn;

    @Mock
    private PreparedStatement pstmt;

    @Mock
    private ResultSet resultSet;

    @InjectMocks
    private SpecialistDAO specialistDAO;

    @BeforeEach
    public void setup() {
        specialistDAO = new SpecialistDAO(conn);
    }

    @Test
    public void testAddSpecialist_Succeeds() {
        // Arrange
        String specialistName = "John Doe";
        when(conn.prepareStatement(anyString())).thenReturn(pstmt);
        when(pstmt.executeUpdate()).thenReturn(1);
        when(pstmt.setString(anyInt(), anyString())).thenReturn(pstmt);

        // Act
        boolean result = specialistDAO.addSpecialist(specialistName);

        // Assert
        assertEquals(true, result);
        verify(conn, times(1)).prepareStatement(anyString());
        verify(pstmt, times(1)).setString(anyInt(), anyString());
        verify(pstmt, times(1)).executeUpdate();
    }

    @Test
    public void testAddSpecialist_Fails() {
        // Arrange
        String specialistName = "John Doe";
        when(conn.prepareStatement(anyString())).thenReturn(pstmt);
        when(pstmt.executeUpdate()).thenThrow(new Exception("Test exception"));

        // Act and Assert
        assertThrows(Exception.class, () -> specialistDAO.addSpecialist(specialistName));
        verify(conn, times(1)).prepareStatement(anyString());
        verify(pstmt, times(1)).setString(anyInt(), anyString());
    }

    @Test
    public void testAddSpecialist_NullInput() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> specialistDAO.addSpecialist(null));
    }

    @Test
    public void testGetAllSpecialist_Succeeds() {
        // Arrange
        when(conn.prepareStatement(anyString())).thenReturn(pstmt);
        when(pstmt.executeQuery()).thenReturn(resultSet);
        when(resultSet.next()).thenReturn(true, false);
        when(resultSet.getInt(1)).thenReturn(1);
        when(resultSet.getString(2)).thenReturn("John Doe");

        // Act
        List<Specialist> specialists = specialistDAO.getAllSpecialist();

        // Assert
        assertEquals(1, specialists.size());
        Specialist specialist = specialists.get(0);
        assertEquals(1, specialist.getId());
        assertEquals("John Doe", specialist.getSpecialistName());
        verify(conn, times(1)).prepareStatement(anyString());
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    public void testGetAllSpecialist_EmptyResultSet() {
        // Arrange
        when(conn.prepareStatement(anyString())).thenReturn(pstmt);
        when(pstmt.executeQuery()).thenReturn(resultSet);
        when(resultSet.next()).thenReturn(false);

        // Act
        List<Specialist> specialists = specialistDAO.getAllSpecialist();

        // Assert
        assertEquals(0, specialists.size());
        verify(conn, times(1)).prepareStatement(anyString());
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    public void testGetAllSpecialist_NullResultSet() {
        // Arrange
        when(conn.prepareStatement(anyString())).thenReturn(pstmt);
        when(pstmt.executeQuery()).thenReturn(null);

        // Act and Assert
        assertThrows(NullPointerException.class, () -> specialistDAO.getAllSpecialist());
    }
}