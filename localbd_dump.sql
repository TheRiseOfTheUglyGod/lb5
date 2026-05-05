--
-- PostgreSQL database dump
--

\restrict NIYeBbNUU5AJq1rDT8sjj8ML5bGsBtO7dNGlOvensubBadcbbqeFDArSeqLOspl

-- Dumped from database version 18.3
-- Dumped by pg_dump version 18.3

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

ALTER TABLE IF EXISTS ONLY public.exams DROP CONSTRAINT IF EXISTS exams_pkey;
ALTER TABLE IF EXISTS public.exams ALTER COLUMN id DROP DEFAULT;
DROP SEQUENCE IF EXISTS public.exams_id_seq;
DROP TABLE IF EXISTS public.exams;
SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: exams; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.exams (
    id integer NOT NULL,
    nameobj character varying(100) NOT NULL,
    studentid character varying(50) NOT NULL,
    teacherid character varying(50) NOT NULL,
    score integer,
    CONSTRAINT exams_score_check CHECK (((score >= 2) AND (score <= 5)))
);


--
-- Name: exams_id_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.exams_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: exams_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: -
--

ALTER SEQUENCE public.exams_id_seq OWNED BY public.exams.id;


--
-- Name: exams id; Type: DEFAULT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.exams ALTER COLUMN id SET DEFAULT nextval('public.exams_id_seq'::regclass);


--
-- Data for Name: exams; Type: TABLE DATA; Schema: public; Owner: -
--

COPY public.exams (id, nameobj, studentid, teacherid, score) FROM stdin;
1	Математика	S001	T001	5
2	Физика	S002	T002	4
3	Информатика	S003	T003	3
4	Математика	1435	8765	5
5	Математика	4316	7356	5
\.


--
-- Name: exams_id_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.exams_id_seq', 5, true);


--
-- Name: exams exams_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.exams
    ADD CONSTRAINT exams_pkey PRIMARY KEY (id);


--
-- PostgreSQL database dump complete
--

\unrestrict NIYeBbNUU5AJq1rDT8sjj8ML5bGsBtO7dNGlOvensubBadcbbqeFDArSeqLOspl

