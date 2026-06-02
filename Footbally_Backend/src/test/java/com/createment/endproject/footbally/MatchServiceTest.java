package com.createment.endproject.footbally;

import com.createment.endproject.footbally.matches.entity.DTO.CreateMatchDTO;
import com.createment.endproject.footbally.matches.entity.DTO.MatchDTO;
import com.createment.endproject.footbally.matches.entity.DTO.UpdateMatchDTO;
import com.createment.endproject.footbally.matches.entity.Match;
import com.createment.endproject.footbally.matches.repository.MatchRepository;
import com.createment.endproject.footbally.matches.service.MatchService;
import com.createment.endproject.footbally.players.entity.DTOs.PlayerCreateDTO;
import com.createment.endproject.footbally.players.entity.DTOs.PlayerDTO;
import com.createment.endproject.footbally.players.entity.DTOs.PlayerUpdateDTO;
import com.createment.endproject.footbally.players.entity.Player;
import com.createment.endproject.footbally.players.repository.PlayerRepository;
import com.createment.endproject.footbally.players.service.PlayerService;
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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MatchServiceTest {

    @Mock
    private TeamsService teamService;

    @Mock
    private PlayerRepository playerRepository;

    @Mock
    private TeamsRepository teamsRepository;

    @Mock
    private MatchRepository matchRepository;


    @InjectMocks
    MatchService matchService;

    @Test
    void shouldReturnAllMatches() {
        Match mockMatch = DataCreationUtil.createMatch();
        Match mockMatch2 = DataCreationUtil.createMatch();
        when(matchRepository.findAll((Pageable) any())).thenReturn(new PageImpl<>(List.of(mockMatch, mockMatch2)));
        Page<MatchDTO> allMatches = matchService.getMatches(1, 10);
        for (MatchDTO match: allMatches) {
            assertNotNull(match);
        }
    }

    @Test
    void givenAMatchWhenGetMatchesIsInvokedCorrectDataIsReturned() {
        Match mockMatch = DataCreationUtil.createMatch();
        when(matchRepository.findAll((Pageable) any())).thenReturn(new PageImpl<>(List.of(mockMatch)));

        Page<MatchDTO> allMatches = matchService.getMatches(1, 10);
        MatchDTO match = allMatches.getContent().get(0);

        assertEquals(1,match.id());
        assertEquals("Jan 01 2000 - 01:00pm",match.date());
        assertEquals(1000,match.attendance());
        assertEquals(mockMatch.getHomeTeam().toDTO(),match.homeTeam());
        assertEquals(mockMatch.getAwayTeam().toDTO(),match.awayTeam());
        assertEquals("mockReferee",match.referee());
        assertEquals(10,match.gameWeek());
        assertEquals(2,match.homeGoalCount());
        assertEquals(4,match.awayGoalCount());
        assertEquals("10,20",match.homeGoalTimings());
        assertEquals("30,40,50,55",match.awayGoalTimings());
        assertEquals(2,match.homeCornerCount());
        assertEquals(3,match.awayCornerCount());
        assertEquals(6,match.homeYellowCards());
        assertEquals(4,match.homeRedCards());
        assertEquals(7,match.awayYellowCards());
        assertEquals(5,match.awayRedCards());
        assertEquals(20,match.homeShotsOnTarget());
        assertEquals(30,match.awayShotsOnTarget());
        assertEquals(9,match.homeFouls());
        assertEquals(11,match.awayFouls());
        assertEquals(40,match.homePossession());
        assertEquals(30,match.awayPossession());
        assertEquals("mockStadium",match.stadiumName());
    }

    @Test
    void shouldReturnAMatchByIDWithCorrectData() {
        Match mockMatch = DataCreationUtil.createMatch();
        when(matchRepository.findById(any())).thenReturn(Optional.of(mockMatch));

        MatchDTO match = matchService.getMatchById(1);

        assertEquals(1,match.id());
        assertEquals("Jan 01 2000 - 01:00pm",match.date());
        assertEquals(1000,match.attendance());
        assertEquals(mockMatch.getHomeTeam().toDTO(),match.homeTeam());
        assertEquals(mockMatch.getAwayTeam().toDTO(),match.awayTeam());
        assertEquals("mockReferee",match.referee());
        assertEquals(10,match.gameWeek());
        assertEquals(2,match.homeGoalCount());
        assertEquals(4,match.awayGoalCount());
        assertEquals("10,20",match.homeGoalTimings());
        assertEquals("30,40,50,55",match.awayGoalTimings());
        assertEquals(2,match.homeCornerCount());
        assertEquals(3,match.awayCornerCount());
        assertEquals(6,match.homeYellowCards());
        assertEquals(4,match.homeRedCards());
        assertEquals(7,match.awayYellowCards());
        assertEquals(5,match.awayRedCards());
        assertEquals(20,match.homeShotsOnTarget());
        assertEquals(30,match.awayShotsOnTarget());
        assertEquals(9,match.homeFouls());
        assertEquals(11,match.awayFouls());
        assertEquals(40,match.homePossession());
        assertEquals(30,match.awayPossession());
        assertEquals("mockStadium",match.stadiumName());
    }

    @Test
    void shouldDeleteAMatchById() {
        Match mockMatch = DataCreationUtil.createMatch();

        doNothing().when(matchRepository).deleteById(Long.valueOf(1));

        matchService.deleteMatch(1);
        verify(matchRepository).deleteById(Long.valueOf(1));
    }

    @Test
    void shouldCreateANewMatch() {
        CreateMatchDTO createMatchDTO = DataCreationUtil.createCreateMatchDTO();
        ArgumentCaptor<Match> matchCaptor = ArgumentCaptor.forClass(Match.class);

        when(teamsRepository.findById(any())).thenReturn(Optional.of(DataCreationUtil.createTeam()));
        when(matchRepository.save(matchCaptor.capture())).thenReturn(mock());

        matchService.createMatch(createMatchDTO);
        Match matchValues = matchCaptor.getValue();

        assertEquals(createMatchDTO.date(), matchValues.getDate_GMT());
        assertEquals(createMatchDTO.attendance(), matchValues.getAttendance());
        assertEquals(createMatchDTO.referee(), matchValues.getReferee());
        assertEquals(createMatchDTO.gameWeek(), matchValues.getGameWeek());
        assertEquals(createMatchDTO.homeGoalCount(), matchValues.getHomeTeamGoalCount());
        assertEquals(createMatchDTO.awayGoalCount(), matchValues.getAwayTeamGoalCount());
        assertEquals(createMatchDTO.homeGoalTimings(), matchValues.getHomeTeamGoalTimings());
        assertEquals(createMatchDTO.awayGoalTimings(), matchValues.getAwayTeamGoalTimings());
        assertEquals(createMatchDTO.homeCornerCount(), matchValues.getHomeTeamCornerCount());
        assertEquals(createMatchDTO.awayCornerCount(), matchValues.getAwayTeamCornerCount());
        assertEquals(createMatchDTO.homeYellowCards(), matchValues.getHomeTeamYellowCards());
        assertEquals(createMatchDTO.awayYellowCards(), matchValues.getAwayTeamYellowCards());
        assertEquals(createMatchDTO.homeRedCards(), matchValues.getHomeTeamRedCards());
        assertEquals(createMatchDTO.awayRedCards(), matchValues.getAwayTeamRedCards());
        assertEquals(createMatchDTO.homeShotsOnTarget(), matchValues.getHomeTeamShotsOnTarget());
        assertEquals(createMatchDTO.awayShotsOnTarget(), matchValues.getAwayTeamShotsOnTarget());
        assertEquals(createMatchDTO.homeFouls(), matchValues.getHomeTeamFouls());
        assertEquals(createMatchDTO.awayFouls(), matchValues.getAwayTeamFouls());
        assertEquals(createMatchDTO.homePossession(), matchValues.getHomeTeamPossession());
        assertEquals(createMatchDTO.awayPossession(), matchValues.getAwayTeamPossession());
        assertEquals(createMatchDTO.stadiumName(), matchValues.getStadiumName());

    }

    @Test
    void shouldUpdateAMatch() {
        Match matchToUpdate = DataCreationUtil.updateMatch();
        UpdateMatchDTO updatedMatchDTO = DataCreationUtil.createUpdatedMatchDTO();
        ArgumentCaptor<Match> matchArgumentCaptor = ArgumentCaptor.forClass(Match.class);

        when(matchRepository.save(matchArgumentCaptor.capture())).thenReturn(matchToUpdate);
        when(teamsRepository.findById(any())).thenReturn(Optional.of(DataCreationUtil.createTeam()));

        matchService.updateMatch(1, updatedMatchDTO);
        Match capturedMatch = matchArgumentCaptor.getValue();

        assertEquals(updatedMatchDTO.date(), capturedMatch.getDate_GMT());
        assertEquals(updatedMatchDTO.attendance(), capturedMatch.getAttendance());
        assertEquals(updatedMatchDTO.referee(), capturedMatch.getReferee());
        assertEquals(updatedMatchDTO.gameWeek(), capturedMatch.getGameWeek());
        assertEquals(updatedMatchDTO.homeGoalCount(), capturedMatch.getHomeTeamGoalCount());
        assertEquals(updatedMatchDTO.awayGoalCount(), capturedMatch.getAwayTeamGoalCount());
        assertEquals(updatedMatchDTO.homeGoalTimings(), capturedMatch.getHomeTeamGoalTimings());
        assertEquals(updatedMatchDTO.awayGoalTimings(), capturedMatch.getAwayTeamGoalTimings());
        assertEquals(updatedMatchDTO.homeCornerCount(), capturedMatch.getHomeTeamCornerCount());
        assertEquals(updatedMatchDTO.awayCornerCount(), capturedMatch.getAwayTeamCornerCount());
        assertEquals(updatedMatchDTO.homeYellowCards(), capturedMatch.getHomeTeamYellowCards());
        assertEquals(updatedMatchDTO.awayYellowCards(), capturedMatch.getAwayTeamYellowCards());
        assertEquals(updatedMatchDTO.homeRedCards(), capturedMatch.getHomeTeamRedCards());
        assertEquals(updatedMatchDTO.awayRedCards(), capturedMatch.getAwayTeamRedCards());
        assertEquals(updatedMatchDTO.homeShotsOnTarget(), capturedMatch.getHomeTeamShotsOnTarget());
        assertEquals(updatedMatchDTO.awayShotsOnTarget(), capturedMatch.getAwayTeamShotsOnTarget());
        assertEquals(updatedMatchDTO.homeFouls(), capturedMatch.getHomeTeamFouls());
        assertEquals(updatedMatchDTO.awayFouls(), capturedMatch.getAwayTeamFouls());
        assertEquals(updatedMatchDTO.homePossession(), capturedMatch.getHomeTeamPossession());
        assertEquals(updatedMatchDTO.awayPossession(), capturedMatch.getAwayTeamPossession());
        assertEquals(updatedMatchDTO.stadiumName(), capturedMatch.getStadiumName());
    }
}



//    @Test
//    void executeTest() {
//        Account account = mock(Account.class);
//        Transaction transaction = new DepositTransaction(account, 10.00);
//        when(account.getBalance()).thenReturn(20.00);
//        transaction.execute();
//        assertEquals(20.00, account.getBalance());
//    }