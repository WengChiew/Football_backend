package com.createment.endproject.footbally;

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

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PlayerServiceTest {


    @Mock
    private TeamsService teamService;

    @Mock
    private PlayerRepository playerRepository;

    @Mock
    private TeamsRepository teamsRepository;


    @InjectMocks
    PlayerService playerService;

//    public static final Team = new Team("Mock team", 2023, "Mock Stadium", "Mock city", "mocklogo");
//    public static final Player player = new Player("Player mock","1997-08-10", "Netherlands", team);
//    public static final Player player2 = new Player("Player mock 2", "1999-01-01", "Uganda", team);


    @Test
    void shouldReturnAllPlayers() {
//        setPlayers(playerService);
        Player mockPlayer = DataCreationUtil.createPlayer();
        when(playerRepository.findAll((Pageable) any())).thenReturn(new PageImpl<>(List.of(mockPlayer)));

        Page<PlayerDTO> allplayers = playerService.getPlayers(1, 10);
        assertNotNull(allplayers);
    }

    @Test
    void givenAPlayerWhenGetPlayersIsInvokedCorrectDataIsReturned() {
        Player mockPlayer = DataCreationUtil.createPlayer();
        when(playerRepository.findAll((Pageable) any())).thenReturn(new PageImpl<>(List.of(mockPlayer)));

        Page<PlayerDTO> allPlayers = playerService.getPlayers(1, 10);
        PlayerDTO player = allPlayers.getContent().get(0);

        assertEquals(1, player.id());
        assertEquals("Mock player", player.fullName());
        assertEquals("1997-08-10", player.dateofbirth());
        assertEquals("Netherlands", player.nationality());
        assertEquals("Midfielder", player.fieldPosition());
        assertEquals(200, player.minutesPlayed());
        assertEquals(5, player.appearances());
        assertEquals(2, player.goals());
        assertEquals(mockPlayer.getTeam().toDTO(), player.teamDTO());
        assertEquals("image", player.imagePath());
    }

    @Test
    void shouldReturnAPlayerByIDWithCorrectData() {
        Player mockPlayer = DataCreationUtil.createPlayer();
        when(playerRepository.findById(any())).thenReturn(Optional.of(mockPlayer));

        PlayerDTO player = playerService.getPlayer(1);

        assertEquals(1, player.id());
        assertEquals("Mock player", player.fullName());
        assertEquals("1997-08-10", player.dateofbirth());
        assertEquals("Netherlands", player.nationality());
        assertEquals("Midfielder", player.fieldPosition());
        assertEquals(200, player.minutesPlayed());
        assertEquals(5, player.appearances());
        assertEquals(2, player.goals());
        assertEquals(mockPlayer.getTeam().toDTO(), player.teamDTO());
        assertEquals("image", player.imagePath());
    }

    @Test
    void shouldDeleteAPlayerById() {
        Player mockPlayer = DataCreationUtil.createPlayer();

        doNothing().when(playerRepository).deleteById(1);

        playerService.deletePlayer(1);
        verify(playerRepository).deleteById(1);
    }

    @Test
    void shouldCreateANewPlayer() {
        PlayerCreateDTO playerCreateDTO = DataCreationUtil.createPlayerCreateDTO();

        when(playerRepository.save(any())).thenReturn(DataCreationUtil.createPlayer());
        when(teamsRepository.findById(any())).thenReturn(Optional.of(DataCreationUtil.createTeam()));

        PlayerDTO newPlayer = playerService.createPlayer(playerCreateDTO);

        assertNotNull(newPlayer);
    }

    @Test
    void shouldUpdateAPlayer() {
        Player updatedPlayer = DataCreationUtil.createUpdatedPlayer();
        PlayerUpdateDTO playerUpdateDTO = DataCreationUtil.createUpdatePlayerDTO();
        ArgumentCaptor<Player> playerArgumentCaptor = ArgumentCaptor.forClass(Player.class);
        when(playerRepository.save(playerArgumentCaptor.capture())).thenReturn(updatedPlayer);
        when(teamsRepository.findById(any())).thenReturn(Optional.of(DataCreationUtil.createTeam(playerUpdateDTO.getTeamId())));

        PlayerDTO playerUpdated = playerService.updatePlayer(1, playerUpdateDTO);

        Player capturedPlayer = playerArgumentCaptor.getValue();

        assertEquals(capturedPlayer.getId(), playerUpdated.id());
        assertEquals(capturedPlayer.getFullName(), playerUpdated.fullName());
        assertEquals(capturedPlayer.getDateOfBirth(), playerUpdated.dateofbirth());
        assertEquals(capturedPlayer.getNationality(), playerUpdated.nationality());
        assertEquals(capturedPlayer.getTeam().getName(), playerUpdated.teamDTO().name());
        assertEquals(capturedPlayer.getTeam().getId(), playerUpdated.teamDTO().id());
        assertEquals(capturedPlayer.getAppearances(), playerUpdated.appearances());
        assertEquals(capturedPlayer.getGoals(), playerUpdated.goals());
        assertEquals(capturedPlayer.getMinutesPlayed(), playerUpdated.minutesPlayed());
        assertEquals(capturedPlayer.getFieldPosition(), playerUpdated.fieldPosition());
        assertEquals(capturedPlayer.getImagePath(), playerUpdated.imagePath());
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