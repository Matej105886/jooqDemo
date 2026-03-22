-- Osoba
ALTER TABLE public.osoba ALTER COLUMN id DROP DEFAULT;
DROP SEQUENCE IF EXISTS osoba_id_seq;
CREATE SEQUENCE osoba_id_seq START 1;
ALTER TABLE public.osoba ALTER COLUMN id SET DEFAULT nextval('osoba_id_seq');

-- Predmet
ALTER TABLE public.predmet ALTER COLUMN id DROP DEFAULT;
DROP SEQUENCE IF EXISTS predmet_id_seq;
CREATE SEQUENCE predmet_id_seq START 1;
ALTER TABLE public.predmet ALTER COLUMN id SET DEFAULT nextval('predmet_id_seq');

-- Znamka
ALTER TABLE public.znamka ALTER COLUMN id DROP DEFAULT;
DROP SEQUENCE IF EXISTS znamka_id_seq;
CREATE SEQUENCE znamka_id_seq START 1;
ALTER TABLE public.znamka ALTER COLUMN id SET DEFAULT nextval('znamka_id_seq');