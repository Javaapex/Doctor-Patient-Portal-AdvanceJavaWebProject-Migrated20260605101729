package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SpecialistTest {

    @Mock
    private Specialist specialist;

    @InjectMocks
    private Specialist specialistInstance;

    @BeforeEach
    void setup() {
        specialistInstance = new Specialist();
    }

    @Test
    void testConstructor_NoArgs() {
        specialistInstance = new Specialist();
        assertEquals(0, specialistInstance.getId());
        assertEquals(null, specialistInstance.getSpecialistName());
    }

    @Test
    void testConstructor_WithArgs() {
        specialistInstance = new Specialist(1, "John Doe");
        assertEquals(1, specialistInstance.getId());
        assertEquals("John Doe", specialistInstance.getSpecialistName());
    }

    @Test
    void testGetId() {
        specialistInstance.setId(10);
        assertEquals(10, specialistInstance.getId());
    }

    @Test
    void testSetId_Null() {
        assertThrows(NullPointerException.class, () -> specialistInstance.setId(null));
    }

    @Test
    void testGetSpecialistName() {
        specialistInstance.setSpecialistName("Jane Doe");
        assertEquals("Jane Doe", specialistInstance.getSpecialistName());
    }

    @Test
    void testSetSpecialistName_Null() {
        assertThrows(NullPointerException.class, () -> specialistInstance.setSpecialistName(null));
    }
}