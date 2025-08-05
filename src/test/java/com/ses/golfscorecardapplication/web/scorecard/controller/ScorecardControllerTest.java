package com.ses.golfscorecardapplication.web.scorecard.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ses.golfscorecardapplication.service.scorecard.ScorecardService;
import com.ses.golfscorecardapplication.web.scorecard.dto.ScoreEntryDTO;
import com.ses.golfscorecardapplication.web.scorecard.dto.ScorecardDTO;
import com.ses.golfscorecardapplication.web.scorecard.dto.ScorecardRequestDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ScorecardController.class)
public class ScorecardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ScorecardController controller;

    @Autowired
    ObjectMapper objectMapper;

    @MockBean
    private ScorecardService scorecardService;

    @Test
    void contextLoads() {
        assertThat(controller).isNotNull();
    }

    @Test
    void requestScorecard_returnsScorecardDTO_successfully() throws Exception {
        UUID playerId = UUID.randomUUID();
        UUID golfClubId = UUID.randomUUID();
        UUID scorecardId = UUID.randomUUID();
        LocalDateTime createdAt = LocalDateTime.now();

        ScorecardRequestDTO requestDTO = new ScorecardRequestDTO(scorecardId, playerId, golfClubId);
        ScorecardDTO responseDTO = new ScorecardDTO(scorecardId, playerId, golfClubId, createdAt);

        when(scorecardService.requestScorecard(playerId, golfClubId)).thenReturn(responseDTO);

        mockMvc.perform(post("/api/scorecards/request")
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.scorecardId").value(scorecardId.toString()))
                .andExpect(jsonPath("$.playerId").value(playerId.toString()))
                .andExpect(jsonPath("$.golfClubId").value(golfClubId.toString()))
                .andExpect(jsonPath("$.createdAt").exists());
    }

    @Test
    void addScore_returnsOk() throws Exception {
        UUID scorecardId = UUID.randomUUID();
        ScoreEntryDTO entry = new ScoreEntryDTO(5, 4, "Birdie");

        mockMvc.perform(post("/api/scorecards/" + scorecardId + "/score")
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(entry)))
                .andExpect(status().isOk());

        verify(scorecardService).addScore(scorecardId, 5, 4, "Birdie");
    }

    @Test
    void getScorecard_returnScorecardDTO() throws Exception {
        UUID scorecardId = UUID.randomUUID();
        ScorecardDTO dto = new ScorecardDTO(scorecardId, UUID.randomUUID(), UUID.randomUUID(), LocalDateTime.now());

        when(scorecardService.getScorecard(scorecardId)).thenReturn(dto);

        mockMvc.perform(get("/api/scorecards/" + scorecardId))
                .andExpect(status().isOk())
                .andExpect((jsonPath("$.scorecardId").value(scorecardId.toString())));
    }

    @Test
    void finaliseScorecard_returnsNoContent() throws Exception {
        UUID scorecardId = UUID.randomUUID();

        mockMvc.perform(post("/api/scorecards/" + scorecardId + "/submit"))
                .andExpect(status().isNoContent());

        verify(scorecardService).submitScorecard(scorecardId);
    }

    @Test
    void finaliseScorecard_whenAlreadyFinalised_returnsForbidden() throws Exception {
        UUID scorecardId = UUID.randomUUID();

        doThrow(new IllegalStateException("scorecard is already finalised"))
                .when(scorecardService).submitScorecard(scorecardId);

        mockMvc.perform(post("/api/scorecards/" + scorecardId + "/submit"))
                .andExpect(status().isForbidden())
                .andExpect(content().string("scorecard is already finalised"));
    }

    @Test
    void deleteScorecard_whenNotFinalised_returnsNoContent() throws Exception {
        UUID scorecardId = UUID.randomUUID();

        mockMvc.perform(delete("/api/scorecards/" + scorecardId))
                .andExpect(status().isNoContent());

        verify(scorecardService).deleteScorecard(scorecardId);
    }

    @Test
    void deleteScorecard_whenFinalised_returnsForbidden() throws Exception {
        UUID scorecardId = UUID.randomUUID();

        doThrow(new IllegalStateException("Cannot delete a submitted scorecard"))
                .when(scorecardService).deleteScorecard(scorecardId);

        mockMvc.perform(delete("/api/scorecards/" + scorecardId))
                .andExpect(status().isForbidden())
                .andExpect(content().string("Cannot delete a submitted scorecard"));
    }

    @Test
    void getAllScorecardsForPlayer_returnsListOfScorecards() throws Exception {
        UUID playerId = UUID.randomUUID();
        UUID golfClubId = UUID.randomUUID();
        UUID scorecardId = UUID.randomUUID();
        LocalDateTime createdAt = LocalDateTime.now();

        List<ScorecardDTO> mockScorecards = List.of(
                new ScorecardDTO(scorecardId, playerId, golfClubId, createdAt)
        );

        when(scorecardService.getAllScorecardsForPlayer(playerId)).thenReturn(mockScorecards);

        mockMvc.perform(get("/api/scorecards/player/{playerId}", playerId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].scorecardId").value(scorecardId.toString()))
                .andExpect(jsonPath("$[0].playerId").value(playerId.toString()))
                .andExpect(jsonPath("$[0].golfClubId").value(golfClubId.toString()));
    }
}
