package com.equipit.equipment;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDate;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class EquipmentServiceTest {

    @Mock
    private EquipmentRepository repository;

    private EquipmentService service;

    @BeforeEach
    void setUp() {
        service = new EquipmentService(repository);
    }

    @Test
    void borrowEquipment_shouldMakeEquipmentUnavailableAndSaveBorrowerIdentityAndAutomaticallySetBorrowDate() {
        Equipment equipment = new Equipment();
        equipment.setAvailable(true);

        when(repository.findById(1L))
                .thenReturn(Optional.of(equipment));
        when(repository.save(any(Equipment.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        LocalDateTime before = LocalDateTime.now();
        Equipment result = service.borrowEquipment(1L, "Jean", "Dupont");
        LocalDateTime after = LocalDateTime.now();

        assertFalse(result.isAvailable());
        assertEquals("Jean", result.getBorrowerFirstName());
        assertEquals("Dupont", result.getBorrowerLastName());
        assertNotNull(result.getBorrowedAt());
        assertFalse(result.getBorrowedAt().isBefore(ChronoLocalDate.from(before)));
        assertFalse(result.getBorrowedAt().isAfter(ChronoLocalDate.from(after)));
        verify(repository).save(equipment);
    }

    @Test
    void borrowEquipment_shouldRejectAlreadyBorrowedEquipment() {
        Equipment equipment = new Equipment();
        equipment.setAvailable(false);

        when(repository.findById(1L))
                .thenReturn(Optional.of(equipment));
        assertThrows(
                IllegalStateException.class,
                () -> service.borrowEquipment(1L, "Jean", "Dupont")
        );
        verify(repository, never()).save(any());
    }

    @Test
    void returnEquipment_shouldMakeEquipmentAvailableAndSetReturnDate() {
        Equipment equipment = new Equipment();
        equipment.setAvailable(false);

        when(repository.findById(1L))
                .thenReturn(Optional.of(equipment));
        when(repository.save(any(Equipment.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        LocalDateTime before = LocalDateTime.now();
        Equipment result = service.returnEquipment(1L);
        LocalDateTime after = LocalDateTime.now();

        assertTrue(result.isAvailable());
        assertNotNull(result.getLastReturnedAt());
        assertFalse(result.getLastReturnedAt().isBefore(ChronoLocalDate.from(before)));
        assertFalse(result.getLastReturnedAt().isAfter(ChronoLocalDate.from(after)));
        verify(repository).save(equipment);
    }

    @Test
    void returnEquipment_shouldRejectAlreadyAvailableEquipment() {
        Equipment equipment = new Equipment();
        equipment.setAvailable(true);

        when(repository.findById(1L))
                .thenReturn(Optional.of(equipment));
        assertThrows(
                IllegalStateException.class,
                () -> service.returnEquipment(1L)
        );
        verify(repository, never()).save(any());
    }
}