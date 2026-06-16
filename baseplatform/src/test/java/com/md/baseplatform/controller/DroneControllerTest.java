package com.md.baseplatform.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.md.baseplatform.common.PageResult;
import com.md.baseplatform.domain.Drone;
import com.md.baseplatform.domain.DroneCreateRequest;
import com.md.baseplatform.domain.GeneratedDroneAttributes;
import com.md.baseplatform.exception.GlobalExceptionHandler;
import com.md.baseplatform.service.IDroneService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class DroneControllerTest {

    @Mock
    private IDroneService droneService;

    @InjectMocks
    private DroneController droneController;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();

        mockMvc = MockMvcBuilders.standaloneSetup(droneController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .setMessageConverters(new MappingJackson2HttpMessageConverter())
                .setValidator(validator)
                .build();
        objectMapper = new ObjectMapper();
    }

    @Test
    void should_return_list_when_get_drones() throws Exception {
        when(droneService.list(null, 1, 10))
                .thenReturn(new PageResult<>(Collections.emptyList(), 0));

        mockMvc.perform(get("/api/drones"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void should_return_generated_attributes() throws Exception {
        GeneratedDroneAttributes attrs = new GeneratedDroneAttributes();
        attrs.setModelName("DJI-M1");
        when(droneService.generateAttributes()).thenReturn(attrs);

        mockMvc.perform(get("/api/drones/generate-attributes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.modelName").value("DJI-M1"));
    }

    @Test
    void should_reject_invalid_create_request() throws Exception {
        DroneCreateRequest request = new DroneCreateRequest();

        mockMvc.perform(post("/api/drones")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void should_create_drone_when_valid() throws Exception {
        Drone drone = new Drone();
        drone.setId(1L);
        drone.setModelName("M1");
        drone.setSerialNumber("SN1");
        when(droneService.create(any())).thenReturn(drone);

        DroneCreateRequest request = new DroneCreateRequest();
        request.setModelName("M1");
        request.setSerialNumber("SN1");

        mockMvc.perform(post("/api/drones")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(1));
    }
}
