CREATE TABLE public.osoba (
    jmeno character varying(255) NOT NULL,
    id integer NOT NULL
);
CREATE TABLE public.predmet (
    id integer NOT NULL,
    nazev character varying(255) NOT NULL
);
CREATE TABLE public.znamka (
    id integer NOT NULL,
    ohodnoceni integer NOT NULL,
    datum date NOT NULL,
    predmet_id integer
);
