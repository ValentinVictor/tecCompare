-- overview metrics
select mname,mkey,(select to_char( measuretime, 'DD.MM.YYYY') from metrvalues v where m.metrikid=v.metrikid order by measuretime desc limit 1) lastTime,
(select value from metrvalues v where m.metrikid=v.metrikid order by measuretime desc limit 1) lastVal,
(select value from metrgoals g where m.metrikid=g.metrikid and measuretime > now() order by measuretime asc limit 1) ziel,
(select to_char(measuretime, 'DD.MM.YYYY') from metrgoals g where m.metrikid=g.metrikid  and measuretime > now() order by measuretime asc limit 1) wann,
(select count(*) from metrvalues v where m.metrikid=v.metrikid) CountVal,descr,metrikid from metriken m  order by mgroup desc,mname

select mname,mkey,descr,(select to_char( measuretime, 'DD.MM.YYYY') from metrvalues v where m.metrikid=v.metrikid order by measuretime desc limit 1) lastTime,
(select value from metrvalues v where m.metrikid=v.metrikid order by measuretime desc limit 1) lastVal,
(select value from metrgoals g where m.metrikid=g.metrikid and measuretime > now() order by measuretime asc limit 1) ziel,
(select to_char(measuretime, 'DD.MM.YYYY') from metrgoals g where m.metrikid=g.metrikid  and measuretime > now() order by measuretime asc limit 1) wann
from metriken m  where metrikid in (1,101) order by mgroup desc,mname


== Gewicht eingeben
INSERT INTO metrvalues (metrikid,measuretime,value) VALUES (1,'2025-11-15 00:00:00.000',86.1);

INSERT INTO metrvalues (metrikid,measuretime,value) VALUES (113,'2025-12-14 00:00:00.000',45.14);

== Kommentar eingeben
INSERT INTO metrcomment(metrikid,measuretime, mcomment ) VALUES(113,'2025-12-14', '2% Festgeld 9 Monate');

== mit Kommentar auslesen
select to_char( measuretime, 'DD.MM.YYYY') datum, value, (select mcomment from metrcomment c where c.metrikid = m.metrikid and c.measuretime = m.measuretime) Kommentar  from metrvalues m where m.metrikid =115 order by measuretime desc;

