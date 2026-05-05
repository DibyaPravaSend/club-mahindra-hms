package com.propertyservice.controller;


import com.propertyservice.service.PropertyService;
import com.propertyservice.dto.APIResponse;
import com.propertyservice.dto.PropertyDto;
import com.propertyservice.entity.RoomAvailability;
import com.propertyservice.entity.Rooms;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PropertyController.class)
public class PropertyControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PropertyService propertyService;
    
    @Test
    void testAddProperty() throws Exception {

        // ----------------------------
        // 1. Input JSON string
        // ----------------------------
    	String propertyJson = """
    			{
    			  "id": 1,
    			  "name": "Sunshine Villa",
    			  "numberOfBeds": 3,
    			  "numberOfRooms": 2,
    			  "numberOfBathrooms": 2,
    			  "numberOfGuestAllowed": 5,
    			  "city": "Delhi",
    			  "area": "Dwarka",
    			  "state": "Delhi",
    			  "rooms": [
    			    {
    			      "roomType": "Deluxe",
    			      "basePrice": 2000
    			    },
    			    {
    			      "roomType": "Standard",
    			      "basePrice": 1500
    			    }
    			  ]
    			}
    			""";

        // ----------------------------
        // 2. Mock file
        // ----------------------------
        MockMultipartFile file1 = new MockMultipartFile(
                "files",
                "image1.jpg",
                MediaType.IMAGE_JPEG_VALUE,
                "dummy-image-content".getBytes()
        );

        MockMultipartFile file2 = new MockMultipartFile(
                "files",
                "image2.jpg",
                MediaType.IMAGE_JPEG_VALUE,
                "dummy-image-content-2".getBytes()
        );

        // ----------------------------
        // 3. Mock service response
        // ----------------------------
        PropertyDto dto = new PropertyDto();
        dto.setName("Hotel ABC");

        when(propertyService.addProperty(any(PropertyDto.class), any()))
                .thenReturn(dto);

        // ----------------------------
        // 4. Mock API response
        // ----------------------------
        mockMvc.perform(multipart("/api/v1/property/add-property")
                .file(file1)
                .file(file2)
                .param("property", propertyJson))
                .andExpect(status().isCreated());
    }
    
    @Test
    void testSearchProperty_success() throws Exception {

        APIResponse mockResponse = new APIResponse();
        mockResponse.setMessage("Success");

        Mockito.when(propertyService.searchProperty(anyString(), any(LocalDate.class)))
                .thenReturn(mockResponse);

        mockMvc.perform(get("/api/v1/property/search-property")
                .param("name", "Hotel")
                .param("date", "2026-05-10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Success"));
    }
    
    @Test
    void testGetPropertyById() throws Exception {

        // Mock response
        PropertyDto dto = new PropertyDto();
        dto.setId(1L);
        dto.setName("Hotel ABC");

        APIResponse<PropertyDto> response = new APIResponse<>();
        response.setMessage("Success");
        response.setStatus(200);
        response.setData(dto);

 
        Mockito.when(propertyService.findPropertyById(1L))
                .thenReturn(response);


        mockMvc.perform(get("/api/v1/property/property-id")
                .param("id", "1"))
                .andExpect(status().isOk());
    }
    
    @Test
    void testGetTotalRoomsAvailable() throws Exception {

        RoomAvailability ra1 = new RoomAvailability();
        RoomAvailability ra2 = new RoomAvailability();

        List<RoomAvailability> list = List.of(ra1, ra2);

        when(propertyService.getTotalRoomsAvailable(1L))
                .thenReturn(list);

        mockMvc.perform(get("/api/v1/property/room-available-room-id")
                .param("id", "1"))
                .andExpect(status().isOk());
    }
    
    @Test
    void testGetRoomType() throws Exception {

        Rooms room = new Rooms();
        room.setId(1L);

        when(propertyService.getRoomById(1L))
                .thenReturn(room);

        mockMvc.perform(get("/api/v1/property/room-id")
                .param("id", "1"))
                .andExpect(status().isOk());
    }
    
    @Test
    void testUpdateAvailabilityCount() throws Exception {

        LocalDate date = LocalDate.of(2026, 5, 10);

        // void method → use doNothing()
        doNothing().when(propertyService)
                .updateAvailabilityCount(1L, date);

        mockMvc.perform(put("/api/v1/property/updateavailabilitycount")
                .param("roomId", "1")
                .param("date", "2026-05-10"))
                .andExpect(status().isOk());
    }
    
    
    
    
}
