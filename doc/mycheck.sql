-- MLP,PB,Allianz,Eden
INSERT INTO metrvalues VALUES(101, '2024-10-26 00:00:00.000', 9573.61);
INSERT INTO metrvalues VALUES(102, '2024-10-26 00:00:00.000', 7583.28);
INSERT INTO metrvalues VALUES(103, '2024-10-26 00:00:00.000', 25292.20);
INSERT INTO metrvalues VALUES(106, '2024-10-26 00:00:00.000', 2437.09);

CREATE TABLE metriken (
   metrikid int PRIMARY KEY NOT NULL,
   mname varchar(20) NOT NULL,
   mkey varchar(20),
   descr varchar(160),
   mgroup varchar(20)
);

CREATE TABLE metrvalues (
   metrikid int NOT NULL,
   measuretime timestamp NOT NULL,
   value numeric(10,2) NOT NULL,
   CONSTRAINT metrvalues_pkey PRIMARY KEY (metrikid,measuretime)
);

CREATE TABLE metrgoals (
   metrikid int NOT NULL,
   measuretime timestamp NOT NULL,
   value numeric(12,8) NOT NULL,
   CONSTRAINT metrgoals_pkey PRIMARY KEY (metrikid,measuretime)
);

CREATE TABLE metrcomment (
   measuretime timestamp NOT NULL,
   mcomment text NOT NULL,
   metrikid int NOT NULL,
   CONSTRAINT pk_metrcomment PRIMARY KEY (metrikid,measuretime)
);

ALTER TABLE metrvalues ADD CONSTRAINT metrvalues_fk1 FOREIGN KEY (metrikid) REFERENCES metriken(metrikid);
ALTER TABLE metrgoals ADD CONSTRAINT metrgoals_fk1 FOREIGN KEY (metrikid) REFERENCES metriken(metrikid);
ALTER TABLE metrcomment ADD CONSTRAINT metrcomment_fk FOREIGN KEY (metrikid,measuretime) REFERENCES metrvalues (metrikid,measuretime);

