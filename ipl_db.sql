-- ============================================================
-- IPL Tournament Management System - Database Setup Script
-- ============================================================

CREATE DATABASE IF NOT EXISTS ipl_db;
USE ipl_db;

-- --------------------------------------------------------
-- Table: admin
-- --------------------------------------------------------
CREATE TABLE IF NOT EXISTS admin (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50)  NOT NULL,
    password VARCHAR(50)  NOT NULL
);

-- Default admin credentials (change in production!)
INSERT INTO admin (id, username, password) VALUES (1, 'admin', 'admin')
ON DUPLICATE KEY UPDATE username = username;

-- --------------------------------------------------------
-- Table: team
-- --------------------------------------------------------
CREATE TABLE IF NOT EXISTS team (
    id     INT AUTO_INCREMENT PRIMARY KEY,
    name   VARCHAR(100) NOT NULL,
    coach  VARCHAR(100),
    owner  VARCHAR(100),
    points INT DEFAULT 0
);

-- --------------------------------------------------------
-- Table: player
-- --------------------------------------------------------
CREATE TABLE IF NOT EXISTS player (
    id      INT AUTO_INCREMENT PRIMARY KEY,
    name    VARCHAR(100) NOT NULL,
    role    VARCHAR(50),
    team_id INT,
    FOREIGN KEY (team_id) REFERENCES team(id) ON DELETE SET NULL
);

-- --------------------------------------------------------
-- Table: match_table
-- --------------------------------------------------------
CREATE TABLE IF NOT EXISTS match_table (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    team1      VARCHAR(100) NOT NULL,
    team2      VARCHAR(100) NOT NULL,
    winner     VARCHAR(100),
    match_date VARCHAR(50),
    venue      VARCHAR(100)
);

-- --------------------------------------------------------
-- Sample data (optional - for testing)
-- --------------------------------------------------------
INSERT INTO team (name, coach, owner, points) VALUES
    ('Mumbai Indians',       'Mark Boucher',  'Reliance Industries', 0),
    ('Chennai Super Kings',  'Stephen Fleming','CSK Cricket Ltd',    0),
    ('Royal Challengers',    'Andy Flower',   'United Spirits',      0),
    ('Kolkata Knight Riders','Chandrakant Pandit','Knight Riders Group',0);

INSERT INTO player (name, role, team_id) VALUES
    ('Rohit Sharma',   'Batsman',       1),
    ('Jasprit Bumrah', 'Bowler',        1),
    ('MS Dhoni',       'Wicket-Keeper', 2),
    ('Ravindra Jadeja','All-Rounder',   2),
    ('Virat Kohli',    'Batsman',       3),
    ('Mohammed Siraj', 'Bowler',        3),
    ('Shreyas Iyer',   'Batsman',       4),
    ('Sunil Narine',   'All-Rounder',   4);
