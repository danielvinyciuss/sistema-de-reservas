begin transaction;
SET SEARCH_PATH TO public;

-- FACULDADE
CREATE TABLE faculdade(
    siglafac CHAR(3),
    CONSTRAINT fac_pk PRIMARY KEY(siglafac)
);

-- CAMPI
CREATE TABLE campi(
    siglacampi CHAR(2),
    siglafac CHAR(3) NOT NULL,
    CONSTRAINT camp_pk PRIMARY KEY(siglacampi),
    CONSTRAINT campi_fac_fk FOREIGN KEY (siglafac)
        REFERENCES faculdade(siglafac)
);

-- BLOCO
CREATE TABLE bloco(
    siglacampi CHAR(2),
    idbloco CHAR(4),
    siglafac CHAR(3) NOT NULL,
    CONSTRAINT bloco_pk PRIMARY KEY(siglacampi, idbloco),
    CONSTRAINT bloco_campi_fk FOREIGN KEY (siglacampi)
        REFERENCES campi(siglacampi),
    CONSTRAINT bloco_fac_fk FOREIGN KEY (siglafac)
        REFERENCES faculdade(siglafac)
);

-- SALA
CREATE TABLE sala(
    nmrsala SMALLINT,
    siglacampi CHAR(2),
    idbloco CHAR(4),
    siglafac CHAR(3) NOT NULL,
    CONSTRAINT sala_pk PRIMARY KEY(nmrsala, siglacampi, idbloco),
    CONSTRAINT sala_bloco_fk FOREIGN KEY (siglacampi, idbloco)
        REFERENCES bloco(siglacampi, idbloco),
    CONSTRAINT sala_fac_fk FOREIGN KEY (siglafac)
        REFERENCES faculdade(siglafac)
);

-- EQUIPAMENTO
CREATE TABLE equipamento(
    idequip SERIAL,
    nomeequip VARCHAR(100) NOT NULL,
    siglacampi CHAR(2) NOT NULL,
    siglafac CHAR(3) NOT NULL,
    CONSTRAINT equipamento_pk PRIMARY KEY(idequip),
    CONSTRAINT equipamento_campi_fk FOREIGN KEY (siglacampi)
        REFERENCES campi(siglacampi),
    CONSTRAINT equipamento_fac_fk FOREIGN KEY (siglafac)
        REFERENCES faculdade(siglafac)
);

-- USUÁRIO
CREATE TABLE usuario(
    email VARCHAR(100),
    siglafac CHAR(3) NOT NULL,
    CONSTRAINT usuario_pk PRIMARY KEY(email),
    CONSTRAINT usuario_fac_fk FOREIGN KEY (siglafac)
        REFERENCES faculdade(siglafac)
);

-- RESERVA DE SALA
CREATE TABLE reservaSala(
    emailusuario VARCHAR(100),
    nmrsala SMALLINT,
    siglacampi CHAR(2),
    idbloco CHAR(4),
    data_inicio TIMESTAMP NOT NULL,
    data_fim TIMESTAMP NOT NULL,
    CONSTRAINT reservaSala_pk PRIMARY KEY(emailusuario, nmrsala, siglacampi, idbloco),
    CONSTRAINT reservaSala_usuario_fk FOREIGN KEY (emailusuario)
        REFERENCES usuario(email),
    CONSTRAINT reservaSala_sala_fk FOREIGN KEY (nmrsala, siglacampi, idbloco)
        REFERENCES sala(nmrsala, siglacampi, idbloco)
);

-- RESERVA DE EQUIPAMENTO
CREATE TABLE reservaEquip(
    emailusuario VARCHAR(100),
    idequip INT,
    data_inicio TIMESTAMP NOT NULL,
    data_fim TIMESTAMP NOT NULL,
    CONSTRAINT reservaEquip_pk PRIMARY KEY(emailusuario, idequip),
    CONSTRAINT reservaEquip_usuario_fk FOREIGN KEY (emailusuario)
        REFERENCES usuario(email),
    CONSTRAINT reservaEquip_equip_fk FOREIGN KEY (idequip)
        REFERENCES equipamento(idequip)
);

commit;
end transaction;
