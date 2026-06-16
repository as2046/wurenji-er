package com.md.baseplatform.service.impl;

import com.md.baseplatform.common.PageResult;
import com.md.baseplatform.domain.Drone;
import com.md.baseplatform.domain.DroneCreateRequest;
import com.md.baseplatform.domain.GeneratedDroneAttributes;
import com.md.baseplatform.exception.BusinessException;
import com.md.baseplatform.repository.DroneRepository;
import com.md.baseplatform.service.DroneAttributeGenerator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DroneServiceImplTest {

    @Mock
    private DroneRepository droneRepository;

    @Mock
    private DroneAttributeGenerator attributeGenerator;

    @InjectMocks
    private DroneServiceImpl droneService;

    @Test
    void should_return_page_when_list_called() {
        when(droneRepository.findPage("%m%", 1, 10)).thenReturn(Collections.emptyList());
        when(droneRepository.count("%m%")).thenReturn(0L);

        PageResult<Drone> page = droneService.list("m", 1, 10);

        assertEquals(0, page.getTotal());
        verify(droneRepository).findPage("%m%", 1, 10);
    }

    @Test
    void should_throw_when_drone_not_found() {
        when(droneRepository.findById(1L)).thenReturn(null);
        assertThrows(BusinessException.class, () -> droneService.getById(1L));
    }

    @Test
    void should_create_drone_when_request_valid() {
        DroneCreateRequest request = new DroneCreateRequest();
        request.setModelName("M1");
        request.setSerialNumber("SN1");

        Drone created = droneService.create(request);

        assertNotNull(created.getCreatedAt());
        verify(droneRepository).save(any(Drone.class));
    }

    @Test
    void should_generate_attributes_when_requested() {
        GeneratedDroneAttributes attrs = new GeneratedDroneAttributes();
        attrs.setModelName("X");
        when(attributeGenerator.generate()).thenReturn(attrs);

        GeneratedDroneAttributes result = droneService.generateAttributes();

        assertEquals("X", result.getModelName());
    }

    @Test
    void should_delete_when_exists() {
        Drone drone = new Drone();
        drone.setId(2L);
        when(droneRepository.findById(2L)).thenReturn(drone);
        when(droneRepository.deleteById(2L)).thenReturn(true);

        droneService.delete(2L);

        verify(droneRepository).deleteById(eq(2L));
    }
}
