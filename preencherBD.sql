BEGIN TRANSACTION;
SET SEARCH_PATH TO public;

-- Inserindo a única faculdade UFU
INSERT INTO faculdade (siglafac) VALUES ('UFU');

-- Inserindo os campi da UFU com siglas completas
INSERT INTO campi (siglacampi, siglafac) VALUES 
('CSM', 'UFU'),   -- Santa Mônica
('CEFE', 'UFU'),  -- Educação Física
('CUM', 'UFU'),   -- Umuarama
('CGL', 'UFU'),   -- Glória
('CINT', 'UFU'),  -- Ituiutaba - Pontal
('CMC', 'UFU'),   -- Monte Carmelo
('CPAT', 'UFU');  -- Patos de Minas

-- Inserindo blocos para cada campus
-- Campus Santa Mônica (CSM)
INSERT INTO bloco (siglacampi, idbloco, siglafac) VALUES 
('CSM', '1A', 'UFU'),
('CSM', '1B', 'UFU'),
('CSM', '1C', 'UFU'),
('CSM', '2A', 'UFU'),
('CSM', '2B', 'UFU'),
('CSM', '3A', 'UFU'),
('CSM', '3B', 'UFU'),
('CSM', '3C', 'UFU'),
('CSM', '4A', 'UFU'),
('CSM', '4B', 'UFU'),
('CSM', '5A', 'UFU'),
('CSM', '5B', 'UFU'),
('CSM', '5C', 'UFU'),
('CSM', '6A', 'UFU'),
('CSM', '6B', 'UFU');

-- Campus Educação Física (CEFE)
INSERT INTO bloco (siglacampi, idbloco, siglafac) VALUES 
('CEFE', '1A', 'UFU'),
('CEFE', '1B', 'UFU'),
('CEFE', '2A', 'UFU'),
('CEFE', '2B', 'UFU'),
('CEFE', '3A', 'UFU'),
('CEFE', '3B', 'UFU');

-- Campus Umuarama (CUM)
INSERT INTO bloco (siglacampi, idbloco, siglafac) VALUES 
('CUM', '1A', 'UFU'),
('CUM', '1B', 'UFU'),
('CUM', '2A', 'UFU'),
('CUM', '2B', 'UFU'),
('CUM', '3A', 'UFU'),
('CUM', '3B', 'UFU'),
('CUM', '4A', 'UFU'),
('CUM', '4B', 'UFU');

-- Campus Glória (CGL)
INSERT INTO bloco (siglacampi, idbloco, siglafac) VALUES 
('CGL', '1A', 'UFU'),
('CGL', '1B', 'UFU'),
('CGL', '2A', 'UFU'),
('CGL', '2B', 'UFU'),
('CGL', '3A', 'UFU'),
('CGL', '3B', 'UFU');

-- Campus Ituiutaba - Pontal (CINT)
INSERT INTO bloco (siglacampi, idbloco, siglafac) VALUES 
('CINT', '1A', 'UFU'),
('CINT', '1B', 'UFU'),
('CINT', '2A', 'UFU'),
('CINT', '2B', 'UFU'),
('CINT', '3A', 'UFU'),
('CINT', '3B', 'UFU');

-- Campus Monte Carmelo (CMC)
INSERT INTO bloco (siglacampi, idbloco, siglafac) VALUES 
('CMC', '1A', 'UFU'),
('CMC', '1B', 'UFU'),
('CMC', '2A', 'UFU'),
('CMC', '2B', 'UFU'),
('CMC', '3A', 'UFU'),
('CMC', '3B', 'UFU');

-- Campus Patos de Minas (CPAT)
INSERT INTO bloco (siglacampi, idbloco, siglafac) VALUES 
('CPAT', '1A', 'UFU'),
('CPAT', '1B', 'UFU'),
('CPAT', '2A', 'UFU'),
('CPAT', '2B', 'UFU'),
('CPAT', '3A', 'UFU'),
('CPAT', '3B', 'UFU');

-- Inserindo salas para alguns blocos (exemplos)
-- Blocos do Campus Santa Mônica
INSERT INTO sala (nmrsala, siglacampi, idbloco, siglafac) VALUES 
(101, 'CSM', '1A', 'UFU'),
(102, 'CSM', '1A', 'UFU'),
(103, 'CSM', '1A', 'UFU'),
(201, 'CSM', '1B', 'UFU'),
(202, 'CSM', '1B', 'UFU'),
(203, 'CSM', '1B', 'UFU'),
(301, 'CSM', '2A', 'UFU'),
(302, 'CSM', '2A', 'UFU'),
(303, 'CSM', '2A', 'UFU');

-- Blocos do Campus Umuarama
INSERT INTO sala (nmrsala, siglacampi, idbloco, siglafac) VALUES 
(101, 'CUM', '1A', 'UFU'),
(102, 'CUM', '1A', 'UFU'),
(201, 'CUM', '1B', 'UFU'),
(202, 'CUM', '1B', 'UFU'),
(301, 'CUM', '2A', 'UFU'),
(302, 'CUM', '2A', 'UFU');

-- Blocos do Campus Educação Física
INSERT INTO sala (nmrsala, siglacampi, idbloco, siglafac) VALUES 
(101, 'CEFE', '1A', 'UFU'),
(102, 'CEFE', '1A', 'UFU'),
(201, 'CEFE', '1B', 'UFU'),
(202, 'CEFE', '1B', 'UFU');

-- Inserindo equipamentos para diferentes campi
INSERT INTO equipamento (nomeequip, siglacampi, siglafac) VALUES 
('Projetor Multimídia Epson', 'CSM', 'UFU'),
('Notebook Dell i7', 'CSM', 'UFU'),
('Microscópio Digital Olympus', 'CUM', 'UFU'),
('Kit Química Analítica Completo', 'CUM', 'UFU'),
('Impressora 3D Creality', 'CEFE', 'UFU'),
('Software AutoCAD Licença Educacional', 'CEFE', 'UFU'),
('Tablet Samsung Galaxy Tab', 'CGL', 'UFU'),
('Calculadora Financeira HP 12C', 'CGL', 'UFU'),
('Sistema de Videoconferência', 'CINT', 'UFU'),
('Estação de Trabalho Dell Precision', 'CMC', 'UFU'),
('Mesa Digitalizadora Wacom', 'CPAT', 'UFU'),
('Câmera Fotográfica Canon EOS', 'CSM', 'UFU'),
('Kit Robótica Educacional', 'CUM', 'UFU'),
('Osciloscópio Digital', 'CEFE', 'UFU');

COMMIT;
end transaction;