--Events, location, start time, max par, currenct par count, spots left, skal bruges i EventListView
SELECT e.id, e.title, e.location, e.start_time, e.max_participants,
       COUNT(p.user_id)                      AS participant_count,
       e.max_participants - COUNT(p.user_id) AS spots_left
FROM events e
         JOIN event_participants p ON p.event_id = e.id
GROUP BY e.id
ORDER BY e.start_time;

--Viser kommende events ved at parse tekst til tid, fra nu
SELECT * FROM events
WHERE start_time >= strftime('%Y-%m-%dT%H:%M:%S', 'now')
ORDER BY start_time;

SELECT * FROM events

--Viser et bestemt event, ? her betyder at man selv skal indtaste ID. EventDetailView
SELECT * FROM events WHERE id = ?;

--Henter kategorier fra et bestemt event og bruger ?, så man selv vælger
SELECT c.name
FROM categories c
         JOIN event_categories ec ON ec.category_id = c.id
WHERE ec.event_id = ?;

--Hvem er tilmeld?
SELECT user_id, joined_at
FROM event_participants
WHERE event_id = ?
ORDER BY joined_at;

--Se en brugers events
SELECT e.*
FROM events e
         JOIN event_participants p ON p.event_id = e.id
WHERE p.user_id = ?
ORDER BY e.start_time;

--Alle kategorier. Til Eriks gui.GUI
SELECT name FROM categories ORDER BY name;

--Events i én kategori. Når man skal søge i consollen bruger man '' og skal have første bogstav stort.
SELECT e.*
FROM events e
         JOIN event_categories ec ON ec.event_id = e.id
         JOIN categories c ON c.id = ec.category_id
WHERE c.name = ?
ORDER BY e.start_time;

--Her kan man søge efter et bestemt ord, hvor den så kigger i 3 kolonner, og viser dem hvor der er et match i  mindst én.
SELECT * FROM events
WHERE title LIKE '%' || ?1 || '%'
   OR description LIKE '%' || ?1 || '%'
   OR location LIKE '%' || ?1 || '%'
ORDER BY start_time;

--Gem deltager til db
INSERT INTO event_participants (user_id, event_id) VALUES (?, ?);

--slet deltager fra DB
DELETE FROM event_participants WHERE user_id = ? AND event_id = ?;

--Gem kommentar
INSERT INTO comments (event_id, user_id, text, created_at) VALUES (?, ?, ?, ?);

--Slet kommentar
DELETE FROM comments WHERE id = ?;

--Sidste indsatte information til DB'en
SELECT last_insert_rowid();

INSERT INTO comments (event_id, user_id, text, created_at) VALUES
                                                               (12, 1, 'Hvor lang tid har vi hver til at fremlægge?', '2026-12-10T09:15:00'),
                                                               (12, 3, 'Jeg tror, det er ca. 10 minutter plus spørgsmål.', '2026-12-10T10:40:00'),
                                                               (12, 2, 'Skal vi have en live demo med, eller er slides nok?', '2026-12-11T13:05:00'),
                                                               (12, 4, 'Live demo kommer til at imponere mere, men husk en backup.', '2026-12-11T14:20:00'),
                                                               (12, 5, 'Er der nogen, der har tjekket, om projektoren i FIR.302 virker med HDMI?', '2026-12-12T08:50:00'),
                                                               (12, 1, 'Jeg tager en adapter med, så vi er sikre.', '2026-12-12T09:30:00'),
                                                               (12, 3, 'Skal vi øve det hele igennem i morgen eftermiddag?', '2026-12-13T11:10:00'),
                                                               (12, 2, 'Ja, jeg er klar efter kl. 13.', '2026-12-13T12:00:00'),
                                                               (12, 4, 'Er vi cooked? Jeg er stadig ved at færdiggøre databasen 😅', '2026-12-14T16:45:00'),
                                                               (12, 5, 'Rolig, vi nåede det. Vi ses kl. 08:45 ved lokalet.', '2026-12-15T20:15:00');