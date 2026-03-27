CREATE TABLE continents (
                            continent_id SERIAL PRIMARY KEY,
                            name VARCHAR(100) UNIQUE NOT NULL
);
CREATE TABLE countries (
                           country_id SERIAL PRIMARY KEY,
                           name VARCHAR(100) NOT NULL,
                           population BIGINT NOT NULL,
                           area DOUBLE PRECISION NOT NULL,
                           continent_id INT REFERENCES continents(continent_id)
);
CREATE TABLE people (
                        person_id SERIAL PRIMARY KEY,
                        name VARCHAR(100) NOT NULL
);
CREATE TABLE citizenships (
                              person_id INT REFERENCES people(person_id),
                              country_id INT REFERENCES countries(country_id),
                              PRIMARY KEY(person_id, country_id)
);
INSERT INTO continents(name) VALUES
                                 ('Africa'),
                                 ('Asia'),
                             ('Europe'),
                         ('North America'),
                         ('South America'),
                                 ('Australia'),
                                 ('Antarctica');

INSERT INTO countries(name,population,area,continent_id) VALUES
                                                             ('France',67000000,551695,3),
                                                     ('Germany',83000000,357022,3),
                                                             ('India',1400000000,3287263,2),
                                                             ('China',1440000000,9596961,2),
                                                      ('Brazil',213000000,8515767,5),
                                                             ('Canada',38000000,9984670,4),
                                                         ('Australia',26000000,7692024,6),
                                                             ('Egypt',104000000,1002450,1),
                                                             ('Argentina',45000000,2780400,5),
                                                           ('Finland',5500000,338455,3);

INSERT INTO people(name) VALUES
                             ('John'),
                             ('Maria'),
                             ('Alex'),
                           ('David'),
                             ('Sophia'),
                            ('John'),
                             ('Anna'),
                             ('Michael'),
                         ('Robert'),
                             ('Emma');


INSERT INTO citizenships(person_id,country_id) VALUES
                                                   (1,1),
                                                   (1,2),
                                                   (2,3),
                                             (3,1),
                                                   (3,4),
                                                   (4,5),
                                                   (5,6),
                                                   (6,1),
                                           (7,10),
                                                   (8,3),
                                                   (9,5);

SELECT country_id,name
FROM countries
ORDER BY population DESC
    LIMIT 1;

SELECT name
FROM countries
ORDER BY (population/area) ASC
    LIMIT 10;

SELECT name
FROM countries
WHERE (population/area) >
      (
          SELECT AVG(population/area)
          FROM countries
      );

SELECT name
FROM countries
WHERE LENGTH(name) =
      (
          SELECT MAX(LENGTH(name))
          FROM countries
      );

SELECT name
FROM countries
WHERE name ILIKE '%f%'
ORDER BY name;

SELECT name
FROM countries
ORDER BY ABS(population - (SELECT AVG(population) FROM countries))
    LIMIT 1;

SELECT c.name, COUNT(co.country_id)
FROM continents c
         LEFT JOIN countries co
                   ON c.continent_id = co.continent_id
GROUP BY c.name;


SELECT c.name, SUM(co.area) AS total_area
FROM continents c
         JOIN countries co
              ON c.continent_id = co.continent_id
GROUP BY c.name
ORDER BY total_area DESC;

SELECT c.name,
       AVG(co.population/co.area) AS avg_density
FROM continents c
         JOIN countries co
              ON c.continent_id = co.continent_id
GROUP BY c.name;

SELECT c.name AS continent,
       co.name AS country,
       co.area
FROM continents c
         JOIN countries co
              ON c.continent_id = co.continent_id
WHERE co.area =
      (
          SELECT MIN(area)
          FROM countries
          WHERE continent_id = c.continent_id
      );

SELECT p.name
FROM people p
         LEFT JOIN citizenships c
                   ON p.person_id = c.person_id
WHERE c.country_id IS NULL;

SELECT cont.name
FROM continents cont
         JOIN countries co
              ON cont.continent_id = co.continent_id
         JOIN citizenships c
              ON co.country_id = c.country_id
GROUP BY cont.name
ORDER BY COUNT(c.person_id) DESC
    LIMIT 1;
