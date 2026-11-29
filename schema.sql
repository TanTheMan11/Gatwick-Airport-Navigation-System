-- Gatwick Airport Navigator — database schema
-- SQLite
-- The original database file is not included in this repository.
-- Create an empty database from this file with:
--   sqlite3 "Gatwick Airport Navigator Database.db" < schema.sql
-- Then populate Facility, FacilityConnection, Category and
-- FacilityCategory with the airport data. NavigationHistory is
-- populated by the program as routes are calculated.

CREATE TABLE Facility (
    FacilityID INTEGER NOT NULL PRIMARY KEY,
    FacilityName VARCHAR(30),
    FacilityDescription VARCHAR(100),
    OpeningTime TIME,
    ClosingTime TIME
);

CREATE TABLE FacilityConnection (
    StartingFacilityID INTEGER NOT NULL,
    DestinationFacilityID INTEGER NOT NULL,
    TravelTime FLOAT,
    FOREIGN KEY (StartingFacilityID) REFERENCES Facility(FacilityID),
    FOREIGN KEY (DestinationFacilityID) REFERENCES Facility(FacilityID),
    PRIMARY KEY (StartingFacilityID, DestinationFacilityID)
);

CREATE TABLE Category (
    CategoryID INTEGER NOT NULL PRIMARY KEY,
    CategoryName VARCHAR(30),
    CategoryDescription VARCHAR(50)
);

CREATE TABLE FacilityCategory (
    FacilityID INTEGER NOT NULL,
    CategoryID INTEGER NOT NULL,
    FOREIGN KEY (FacilityID) REFERENCES Facility(FacilityID),
    FOREIGN KEY (CategoryID) REFERENCES Category(CategoryID),
    PRIMARY KEY (FacilityID, CategoryID)
);

CREATE TABLE NavigationHistory (
    RouteID INTEGER NOT NULL PRIMARY KEY,
    StartingFacilityID INTEGER NOT NULL,
    DestinationFacilityID INTEGER NOT NULL,
    Route VARCHAR(100),
    RouteTime FLOAT,
    Date DATE,
    FOREIGN KEY (StartingFacilityID) REFERENCES Facility(FacilityID),
    FOREIGN KEY (DestinationFacilityID) REFERENCES Facility(FacilityID)
);

-- Sample rows from the original project, for reference only.
-- These are examples of the data format, not the full dataset.
-- INSERT INTO Facility VALUES (7, 'Boots', 'All your health and beauty must-haves as well as travel basics and grab-and-go lunches.', '05:00:00', '21:00:00');
-- INSERT INTO Category VALUES (2, 'Food and Beverage', 'Restaurants, cafes, bars, and fast-food outlets catering to passengers and staff.');
-- INSERT INTO FacilityConnection VALUES (6, 7, 0.5);
-- INSERT INTO NavigationHistory VALUES (1, 7, 2, 'Boots (North) Pret a Manger GREGGS', 2.8, '2025-08-15');
