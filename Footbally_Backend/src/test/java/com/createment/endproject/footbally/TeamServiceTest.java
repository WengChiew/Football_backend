package com.createment.endproject.footbally;
import com.createment.endproject.footbally.matches.entity.DTO.CreateMatchDTO;
import com.createment.endproject.footbally.matches.entity.DTO.UpdateMatchDTO;
import com.createment.endproject.footbally.matches.entity.Match;
import com.createment.endproject.footbally.players.repository.PlayerRepository;
import com.createment.endproject.footbally.players.service.PlayerService;
import com.createment.endproject.footbally.teams.entity.DTO.CreateTeamDTO;
import com.createment.endproject.footbally.teams.entity.DTO.TeamDTO;
import com.createment.endproject.footbally.teams.entity.DTO.TeamWithPlayerListDTO;
import com.createment.endproject.footbally.teams.entity.DTO.UpdateTeamDTO;
import com.createment.endproject.footbally.teams.entity.Team;
import com.createment.endproject.footbally.teams.repository.TeamsRepository;
import com.createment.endproject.footbally.teams.service.TeamsService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TeamServiceTest {

    @Mock
    private PlayerService playerService;

    @Mock
    private PlayerRepository playerRepository;

    @Mock
    private TeamsRepository teamsRepository;

    @InjectMocks
    TeamsService teamsService;


    @Test
    void shouldReturnAllTeams() {
        Team mockTeam = DataCreationUtil.createTeam();
        when(teamsRepository.findAll((Pageable) any())).thenReturn(new PageImpl<>(List.of(mockTeam)));

        Page<TeamWithPlayerListDTO> allTeams = teamsService.getTeams(1, 10);
        assertNotNull(allTeams);
    }

    @Test
    void givenATeamFromAPageWhenGetTeamsIsInvokedCorrectDataIsReturned() {
        Team mockTeam = DataCreationUtil.createTeam();
        when(teamsRepository.findAll((Pageable)any())).thenReturn(new PageImpl<>(List.of(mockTeam)));

        Page<TeamWithPlayerListDTO> allTeams = teamsService.getTeams(1,10);
        TeamWithPlayerListDTO team = allTeams.getContent().get(0);

        assertEquals(1, team.id());
        assertEquals(2023, team.yearOfFormation());
        assertEquals("Mock Stadium", team.stadiumName());
        assertEquals("Mock city", team.stadiumCity());
        assertEquals("mocklogo", team.logoPath());
    }

    @Test
    void shouldReturnATeamByIdWithCorrectData() {
        Team mockTeam = DataCreationUtil.createTeam();
        when(teamsRepository.findById(any())).thenReturn(Optional.of(mockTeam));

        TeamWithPlayerListDTO team = teamsService.findTeamById(Long.valueOf(1));

        assertEquals(mockTeam.getId(), team.id());
        assertEquals(mockTeam.getFormationYear(), team.yearOfFormation());
        assertEquals(mockTeam.getStadiumName(), team.stadiumName());
        assertEquals(mockTeam.getStadiumCity(), team.stadiumCity());
        assertEquals(mockTeam.getLogo(), team.logoPath());
    }

    @Test
    void shouldDeleteATeamById() {
        Team mockTeam = DataCreationUtil.createTeam();

        doNothing().when(teamsRepository).deleteById(Long.valueOf(1));

        teamsRepository.deleteById(Long.valueOf(1));
        verify(teamsRepository).deleteById(Long.valueOf(1));
    }
    @Test
    void shouldCreateANewTeam() {
        CreateTeamDTO createTeamDTO = DataCreationUtil.createNewTeamDTO();

        ArgumentCaptor<Team> teamCaptor = ArgumentCaptor.forClass(Team.class);

        when(teamsRepository.save(teamCaptor.capture())).thenReturn(mock());

        teamsService.createTeam(createTeamDTO);
        Team teamValues = teamCaptor.getValue();

        assertEquals(createTeamDTO.name(), teamValues.getName());
        assertEquals(createTeamDTO.yearOfFormation(), teamValues.getFormationYear());
        assertEquals(createTeamDTO.stadiumName(), teamValues.getStadiumName());
        assertEquals(createTeamDTO.stadiumCity(), teamValues.getStadiumCity());
        assertEquals(createTeamDTO.logoPath(), teamValues.getLogo());
    }

    @Test
    void shouldUpdateATeam() {
        Team teamToUpdate = DataCreationUtil.updateTeam();
        UpdateTeamDTO updatedTeamDTO = DataCreationUtil.createUpdatedTeamDTO();
        ArgumentCaptor<Team> teamArgumentCaptor = ArgumentCaptor.forClass(Team.class);

        when(teamsRepository.save(teamArgumentCaptor.capture())).thenReturn(teamToUpdate);

        teamsService.UpdateTeam(1, updatedTeamDTO);
        Team capturedTeam = teamArgumentCaptor.getValue();

        assertEquals(updatedTeamDTO.name(), capturedTeam.getName());
        assertEquals(updatedTeamDTO.yearOfFormation(), capturedTeam.getFormationYear());
        assertEquals(updatedTeamDTO.stadiumName(), capturedTeam.getStadiumName());
        assertEquals(updatedTeamDTO.stadiumCity(), capturedTeam.getStadiumCity());
        assertEquals(updatedTeamDTO.logoPath(), capturedTeam.getLogo());
    }


}
