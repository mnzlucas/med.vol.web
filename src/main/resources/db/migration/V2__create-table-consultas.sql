create table consultas(

    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    medico_id BIGINT not null,
    paciente varchar(100) not null,
    dataConsulta TIMESTAMP WITH TIME ZONE not null,

    constraint fk_consultas_medico_id foreign key(medico_id) references medicos(id)

);