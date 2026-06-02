package com.createment.endproject.footbally.teams.entity;

//import com.createment.endproject.footbally.players.entity.DTO.Player;
import com.createment.endproject.footbally.images.entity.FileData;
import com.createment.endproject.footbally.players.entity.Player;
import com.createment.endproject.footbally.teams.entity.DTO.TeamDTO;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="teams")
public class Team {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    @OneToMany(mappedBy = "team", cascade = CascadeType.DETACH, fetch = FetchType.EAGER)
    private List<Player> players = new ArrayList<>();
    private Integer formationYear;
    private String stadiumName;
    private String stadiumCity;


    @ManyToOne(cascade = CascadeType.DETACH)
    @JoinColumn(name="image_id")
    protected FileData image;

    public Team(Integer id, String name, Integer formationYear, String stadiumName, String stadiumCity, FileData image) {
        this.id = id;
        this.name = name;
        this.formationYear = formationYear;
        this.stadiumName = stadiumName;
        this.stadiumCity = stadiumCity;
        this.image = image;
    }
    public Team(String name, Integer formationYear, String stadiumName, String stadiumCity, FileData image) {
        this.name = name;
        this.formationYear = formationYear;
        this.stadiumName = stadiumName;
        this.stadiumCity = stadiumCity;
        this.image = image;
    }

    public Team(){}

    public TeamDTO toDTO() {
        return new TeamDTO(id, name, formationYear, stadiumName, stadiumCity, image);
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public Integer getFormationYear() {
        return formationYear;
    }

    public String getStadiumName() {
        return stadiumName;
    }

    public String getStadiumCity() {
        return stadiumCity;
    }

    public FileData getImage() {
        return image;
    }
}
