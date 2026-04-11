CREATE TABLE metriken (
	metrikid int4 NOT NULL,
	mname varchar(20) NOT NULL,
	mkey varchar(20) NULL, -- a key for metrics with multiple sources
	descr varchar(160) NULL,
	mgroup varchar(20) NULL,
	dezimal int4 DEFAULT 0 NOT NULL, -- Anzahl der Nachkommastellen bei Anzeigen
	CONSTRAINT metriken_pkey PRIMARY KEY (metrikid)
);
COMMENT ON TABLE public.metriken IS 'Definition einer Metrik';

-- Column comments
COMMENT ON COLUMN public.metriken.mkey IS 'a key for metrics with multiple sources';
COMMENT ON COLUMN public.metriken.dezimal IS 'Anzahl der Nachkommastellen bei Anzeigen';

CREATE TABLE metrgoals (
	metrikid int4 NOT NULL,
	measuretime timestamp NOT NULL,
	value numeric(12, 8) NOT NULL,
	validtime date DEFAULT '2041-06-17'::date NOT NULL, -- mein Hundertster, wenn das Ziel aktiv ist, das Datum wenn es geändert wird
	gcomment varchar NULL, -- ein Kommentar zur Änderung (oder auch des Zieles)
	resolved bool NULL, -- erfolgreich oder nicht
	CONSTRAINT metrgoals_pk PRIMARY KEY (metrikid, measuretime, validtime),
	CONSTRAINT metrgoals_fk1 FOREIGN KEY (metrikid) REFERENCES metriken(metrikid)
);

-- Column comments

COMMENT ON COLUMN public.metrgoals.validtime IS 'mein Hundertster, wenn das Ziel aktiv ist, das Datum wenn es geändert wird';
COMMENT ON COLUMN public.metrgoals.gcomment IS 'ein Kommentar zur Änderung (oder auch des Zieles)';
COMMENT ON COLUMN public.metrgoals.resolved IS 'erfolgreich oder nicht';

CREATE TABLE metrvalues (
	metrikid int4 NOT NULL,
	measuretime timestamp NOT NULL,
	value numeric NOT NULL,
	CONSTRAINT metrvalues_pkey PRIMARY KEY (metrikid, measuretime),
	CONSTRAINT metrvalues_fk1 FOREIGN KEY (metrikid) REFERENCES metriken(metrikid)
);
COMMENT ON TABLE public.metrvalues IS 'Werte einer Metrik';

CREATE TABLE metrcomment (
	measuretime timestamp NOT NULL,
	mcomment text NOT NULL,
	metrikid int4 NOT NULL,
	CONSTRAINT pk_metrcomment PRIMARY KEY (metrikid, measuretime),
	CONSTRAINT metrcomment_fk FOREIGN KEY (metrikid,measuretime) REFERENCES metrvalues(metrikid,measuretime)
);

CREATE TABLE public.keyvalue ( id int4 NOT NULL, value varchar(1000) NOT NULL, CONSTRAINT keyvalue_pk PRIMARY KEY (id));

-- MLP,PB,Allianz,Eden
INSERT INTO metrvalues VALUES(101, '2024-10-26 00:00:00.000', 9573.61);
INSERT INTO metrvalues VALUES(102, '2024-10-26 00:00:00.000', 7583.28);
INSERT INTO metrvalues VALUES(103, '2024-10-26 00:00:00.000', 25292.20);
INSERT INTO metrvalues VALUES(106, '2024-10-26 00:00:00.000', 2437.09);