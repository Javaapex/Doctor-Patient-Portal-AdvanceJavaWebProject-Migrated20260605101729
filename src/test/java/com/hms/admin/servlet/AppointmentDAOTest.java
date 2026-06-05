package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.entity.Appointment;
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
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AppointmentDAOTest {

    @Mock
    private Connection conn;

    @Mock
    private PreparedStatement pstmt;

    @Mock
    private ResultSet resultSet;

    @InjectMocks
    private AppointmentDAO appointmentDAO;

    @BeforeEach
    public void setup() {
        when(conn.prepareStatement(anyString())).thenReturn(pstmt);
        when(pstmt.executeQuery()).thenReturn(resultSet);
    }

    @Test
    public void testAddAppointment() {
        Appointment appointment = new Appointment();
        appointment.setUserId(1);
        appointment.setFullName("John Doe");
        appointment.setGender("Male");
        appointment.setAge("25");
        appointment.setAppointmentDate("2022-01-01");
        appointment.setEmail("john.doe@example.com");
        appointment.setPhone("1234567890");
        appointment.setDiseases("Disease 1");
        appointment.setDoctorId(1);
        appointment.setAddress("Address 1");
        appointment.setStatus("Status 1");

        when(resultSet.next()).thenReturn(true, false);
        when(resultSet.getInt(1)).thenReturn(1);
        when(resultSet.getInt(2)).thenReturn(1);
        when(resultSet.getString(3)).thenReturn("John Doe");
        when(resultSet.getString(4)).thenReturn("Male");
        when(resultSet.getString(5)).thenReturn("25");
        when(resultSet.getString(6)).thenReturn("2022-01-01");
        when(resultSet.getString(7)).thenReturn("john.doe@example.com");
        when(resultSet.getString(8)).thenReturn("1234567890");
        when(resultSet.getString(9)).thenReturn("Disease 1");
        when(resultSet.getInt(10)).thenReturn(1);
        when(resultSet.getString(11)).thenReturn("Address 1");
        when(resultSet.getString(12)).thenReturn("Status 1");

        boolean result = appointmentDAO.addAppointment(appointment);
        assertEquals(true, result);
        verify(pstmt, times(1)).executeUpdate();
    }

    @Test
    public void testAddAppointmentNullAppointment() {
        assertThrows(NullPointerException.class, () -> appointmentDAO.addAppointment(null));
    }

    @Test
    public void testGetAllAppointmentByLoginUser() {
        int userId = 1;
        List<Appointment> appointments = new ArrayList<>();
        Appointment appointment = new Appointment();
        appointment.setUserId(1);
        appointment.setFullName("John Doe");
        appointment.setGender("Male");
        appointment.setAge("25");
        appointment.setAppointmentDate("2022-01-01");
        appointment.setEmail("john.doe@example.com");
        appointment.setPhone("1234567890");
        appointment.setDiseases("Disease 1");
        appointment.setDoctorId(1);
        appointment.setAddress("Address 1");
        appointment.setStatus("Status 1");

        when(resultSet.next()).thenReturn(true, false);
        when(resultSet.getInt(1)).thenReturn(1);
        when(resultSet.getInt(2)).thenReturn(1);
        when(resultSet.getString(3)).thenReturn("John Doe");
        when(resultSet.getString(4)).thenReturn("Male");
        when(resultSet.getString(5)).thenReturn("25");
        when(resultSet.getString(6)).thenReturn("2022-01-01");
        when(resultSet.getString(7)).thenReturn("john.doe@example.com");
        when(resultSet.getString(8)).thenReturn("1234567890");
        when(resultSet.getString(9)).thenReturn("Disease 1");
        when(resultSet.getInt(10)).thenReturn(1);
        when(resultSet.getString(11)).thenReturn("Address 1");
        when(resultSet.getString(12)).thenReturn("Status 1");

        List<Appointment> result = appointmentDAO.getAllAppointmentByLoginUser(userId);
        assertEquals(1, result.size());
        assertEquals(appointment, result.get(0));
    }

    @Test
    public void testGetAllAppointmentByLoginUserEmptyList() {
        int userId = 1;
        List<Appointment> result = appointmentDAO.getAllAppointmentByLoginUser(userId);
        assertEquals(0, result.size());
    }

    @Test
    public void testGetAllAppointmentByLoginDoctor() {
        int doctorId = 1;
        List<Appointment> appointments = new ArrayList<>();
        Appointment appointment = new Appointment();
        appointment.setUserId(1);
        appointment.setFullName("John Doe");
        appointment.setGender("Male");
        appointment.setAge("25");
        appointment.setAppointmentDate("2022-01-01");
        appointment.setEmail("john.doe@example.com");
        appointment.setPhone("1234567890");
        appointment.setDiseases("Disease 1");
        appointment.setDoctorId(1);
        appointment.setAddress("Address 1");
        appointment.setStatus("Status 1");

        when(resultSet.next()).thenReturn(true, false);
        when(resultSet.getInt(1)).thenReturn(1);
        when(resultSet.getInt(2)).thenReturn(1);
        when(resultSet.getString(3)).thenReturn("John Doe");
        when(resultSet.getString(4)).thenReturn("Male");
        when(resultSet.getString(5)).thenReturn("25");
        when(resultSet.getString(6)).thenReturn("2022-01-01");
        when(resultSet.getString(7)).thenReturn("john.doe@example.com");
        when(resultSet.getString(8)).thenReturn("1234567890");
        when(resultSet.getString(9)).thenReturn("Disease 1");
        when(resultSet.getInt(10)).thenReturn(1);
        when(resultSet.getString(11)).thenReturn("Address 1");
        when(resultSet.getString(12)).thenReturn("Status 1");

        List<Appointment> result = appointmentDAO.getAllAppointmentByLoginDoctor(doctorId);
        assertEquals(1, result.size());
        assertEquals(appointment, result.get(0));
    }

    @Test
    public void testGetAppointmentById() {
        int id = 1;
        Appointment appointment = new Appointment();
        appointment.setUserId(1);
        appointment.setFullName("John Doe");
        appointment.setGender("Male");
        appointment.setAge("25");
        appointment.setAppointmentDate("2022-01-01");
        appointment.setEmail("john.doe@example.com");
        appointment.setPhone("1234567890");
        appointment.setDiseases("Disease 1");
        appointment.setDoctorId(1);
        appointment.setAddress("Address 1");
        appointment.setStatus("Status 1");

        when(resultSet.next()).thenReturn(true, false);
        when(resultSet.getInt(1)).thenReturn(1);
        when(resultSet.getInt(2)).thenReturn(1);
        when(resultSet.getString(3)).thenReturn("John Doe");
        when(resultSet.getString(4)).thenReturn("Male");
        when(resultSet.getString(5)).thenReturn("25");
        when(resultSet.getString(6)).thenReturn("2022-01-01");
        when(resultSet.getString(7)).thenReturn("john.doe@example.com");
        when(resultSet.getString(8)).thenReturn("1234567890");
        when(resultSet.getString(9)).thenReturn("Disease 1");
        when(resultSet.getInt(10)).thenReturn(1);
        when(resultSet.getString(11)).thenReturn("Address 1");
        when(resultSet.getString(12)).thenReturn("Status 1");

        Appointment result = appointmentDAO.getAppointmentById(id);
        assertEquals(appointment, result);
    }

    @Test
    public void testGetAppointmentByIdNotFound() {
        int id = 1;
        Appointment result = appointmentDAO.getAppointmentById(id);
        assertNull(result);
    }

    @Test
    public void testUpdateDrAppointmentCommentStatus() {
        int apptId = 1;
        int docId = 1;
        String comment = "Comment 1";

        when(resultSet.next()).thenReturn(true, false);
        when(resultSet.getInt(1)).thenReturn(1);
        when(resultSet.getInt(2)).thenReturn(1);
        when(resultSet.getString(3)).thenReturn("John Doe");
        when(resultSet.getString(4)).thenReturn("Male");
        when(resultSet.getString(5)).thenReturn("25");
        when(resultSet.getString(6)).thenReturn("2022-01-01");
        when(resultSet.getString(7)).thenReturn("john.doe@example.com");
        when(resultSet.getString(8)).thenReturn("1234567890");
        when(resultSet.getString(9)).thenReturn("Disease 1");
        when(resultSet.getInt(10)).thenReturn(1);
        when(resultSet.getString(11)).thenReturn("Address 1");
        when(resultSet.getString(12)).thenReturn("Status 1");

        boolean result = appointmentDAO.updateDrAppointmentCommentStatus(apptId, docId, comment);
        assertEquals(true, result);
        verify(pstmt, times(1)).executeUpdate();
    }

    @Test
    public void testUpdateDrAppointmentCommentStatusNotFound() {
        int apptId = 1;
        int docId = 1;
        String comment = "Comment 1";

        when(resultSet.next()).thenReturn(false);

        boolean result = appointmentDAO.updateDrAppointmentCommentStatus(apptId, docId, comment);
        assertEquals(false, result);
    }

    @Test
    public void testGetAllAppointment() {
        List<Appointment> appointments = new ArrayList<>();
        Appointment appointment = new Appointment();
        appointment.setUserId(1);
        appointment.setFullName("John Doe");
        appointment.setGender("Male");
        appointment.setAge("25");
        appointment.setAppointmentDate("2022-01-01");
        appointment.setEmail("john.doe@example.com");
        appointment.setPhone("1234567890");
        appointment.setDiseases("Disease 1");
        appointment.setDoctorId(1);
        appointment.setAddress("Address 1");
        appointment.setStatus("Status 1");

        when(resultSet.next()).thenReturn(true, false);
        when(resultSet.getInt(1)).thenReturn(1);
        when(resultSet.getInt(2)).thenReturn(1);
        when(resultSet.getString(3)).thenReturn("John Doe");
        when(resultSet.getString(4)).thenReturn("Male");
        when(resultSet.getString(5)).thenReturn("25");
        when(resultSet.getString(6)).thenReturn("2022-01-01");
        when(resultSet.getString(7)).thenReturn("john.doe@example.com");
        when(resultSet.getString(8)).thenReturn("1234567890");
        when(resultSet.getString(9)).thenReturn("Disease 1");
        when(resultSet.getInt(10)).thenReturn(1);
        when(resultSet.getString(11)).thenReturn("Address 1");
        when(resultSet.getString(12)).thenReturn("Status 1");

        List<Appointment> result = appointmentDAO.getAllAppointment();
        assertEquals(1, result.size());
        assertEquals(appointment, result.get(0));
    }

    @Test
    public void testGetAllAppointmentEmptyList() {
        List<Appointment> result = appointmentDAO.getAllAppointment();
        assertEquals(0, result.size());
    }
}