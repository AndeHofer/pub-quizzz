package com.ande.pubquizzz.service;

import com.ande.pubquizzz.database.repositories.TeamRepository;
import com.ande.pubquizzz.dto.ParticipatingTeamDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TeamServiceParticipatingTeamsTest {
    @Mock
    private TeamRepository teamRepository;
    @InjectMocks
    private TeamService teamService;

    @Test
    void returnsTeamsWithTheirParticipationCounts() {
        ParticipatingTeamDTO alpha = new ParticipatingTeamDTO(1L, "Alpha", 2L);
        ParticipatingTeamDTO beta = new ParticipatingTeamDTO(2L, "Beta", 1L);
        when(teamRepository.findTeamsWithParticipations()).thenReturn(List.of(alpha, beta));

        assertThat(teamService.getParticipatingTeams()).containsExactly(alpha, beta);
    }

    @Test
    void returnsEmptyWhenThereAreNoParticipatingTeams() {
        when(teamRepository.findTeamsWithParticipations()).thenReturn(List.of());
        assertThat(teamService.getParticipatingTeams()).isEmpty();
    }
}
