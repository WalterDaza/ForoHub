ALTER TABLE usuarios ADD COLUMN curso_id BIGINT;

ALTER TABLE usuarios
ADD CONSTRAINT fk_usuarios_curso
FOREIGN KEY (curso_id) REFERENCES cursos(id)
ON DELETE SET NULL;