CREATE TABLE avion (
    idAvion BIGINT AUTO_INCREMENT PRIMARY KEY,
    modeloAvion VARCHAR(100) NOT NULL,
    horasVuelo DOUBLE NOT NULL,
    estadoAvion BOOLEAN NOT NULL,
    capacidadPasajeros INT NOT NULL
);
