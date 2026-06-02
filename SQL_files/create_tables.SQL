
CREATE table file_data(
                          id                     INT NOT NULL  AUTO_INCREMENT
    ,file_path              VARCHAR(255)
    ,name                   VARCHAR(255)
    ,type                   VARCHAR(255)
    ,PRIMARY KEY (id)
);

CREATE TABLE teams(
    id INT AUTO_INCREMENT,
    name VARCHAR(50),
    formation_year YEAR,
    stadium_name VARCHAR(255),
    stadium_city VARCHAR(255),
    image_id INT,

    PRIMARY KEY (id),
    FOREIGN KEY(image_id) REFERENCES file_data(id)
);



CREATE TABLE players (
    id INT NOT NULL AUTO_INCREMENT,
    full_name VARCHAR(50),
    date_of_birth DATE,
    nationality VARCHAR(50),
    field_position VARCHAR(20),
    minutes_played INT,
    appearances INT,
    goals INT,
    team_name VARCHAR(50),
    team_id INT,
    image_id INT,
    PRIMARY KEY (id),
    FOREIGN KEY(team_id) REFERENCES teams(id),
    FOREIGN KEY(image_id) REFERENCES file_data(id)
);

CREATE TABLE matches(
   id                        INTEGER AUTO_INCREMENT
  ,date_GMT                  VARCHAR(50)
  ,attendance                INTEGER
  ,home_team_name            VARCHAR(50)
  ,home_team_id              INTEGER
  ,away_team_name            VARCHAR(50)
  ,away_team_id              INTEGER
  ,referee                   VARCHAR(50)
  ,Game_Week                 INTEGER
  ,home_team_goal_count      INTEGER
  ,away_team_goal_count      INTEGER
  ,home_team_goal_timings    VARCHAR(50)
  ,away_team_goal_timings    VARCHAR(50)
  ,home_team_corner_count    INTEGER
  ,away_team_corner_count    INTEGER
  ,home_team_yellow_cards    INTEGER
  ,home_team_red_cards       INTEGER
  ,away_team_yellow_cards    INTEGER
  ,away_team_red_cards       INTEGER
  ,home_team_shots_on_target INTEGER
  ,away_team_shots_on_target INTEGER
  ,home_team_fouls           INTEGER
  ,away_team_fouls           INTEGER
  ,home_team_possession      INTEGER
  ,away_team_possession      INTEGER
  ,stadium_name              VARCHAR(60)
    ,PRIMARY KEY(id)
    ,FOREIGN KEY(home_team_id) REFERENCES teams(id)
    ,FOREIGN KEY(away_team_id) REFERENCES teams(id)
);


