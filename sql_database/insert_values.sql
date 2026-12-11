INSERT INTO location values('EP101', 'EKR');
INSERT INTO location values('EP102', 'EKR');
INSERT INTO location values('EP200', 'EKR');
INSERT INTO location values('MP301', 'MRR');
INSERT INTO location values('MP101', 'MRR');
INSERT INTO location values('MP200', 'MRR');
INSERT INTO location values('ER101','EKR');
INSERT INTO location values('ER209', 'EKR');
INSERT INTO location values('ER304', 'EKR');
INSERT INTO location values('ER407', 'EKR');
INSERT INTO location values('ER502', 'EKR');
INSERT INTO location values('MR105', 'MRR');
INSERT INTO location values('MR203', 'MRR');
INSERT INTO location values('MR308', 'MRR');
INSERT INTO location values('MR412', 'MRR');


INSERT INTO room values('ER101', 101);
INSERT INTO room values('ER209', 209);
INSERT INTO room values('ER304', 304);
INSERT INTO room values('ER407', 407);
INSERT INTO room values('ER502', 502);
INSERT INTO room values('MR105', 105);
INSERT INTO room values('MR203', 203);
INSERT INTO room values('MR308', 308);
INSERT INTO room values('MR412', 412);


INSERT INTO public_space values('EP101', 'EKR LC');
INSERT INTO public_space values('EP102', 'EKR Canteen');
INSERT INTO public_space values('EP200', 'EKR Hallway 2f');
INSERT INTO public_space values('MP301', 'MRR Library');
INSERT INTO public_space values('MP101', 'MRR Canteen');
INSERT INTO public_space values('MP200', 'MRR Hallway 2f');

INSERT INTO account values ('The Goat', 'the_goat@dlsu.edu.ph', '1112223333', '12522333');
INSERT INTO account values ('Jerry Dela Cruz', 'jerry_dela_cruz@dlsu.edu.ph', '3332221111', '12599361');
INSERT INTO account values ('Kotlin Batumbakal', 'kotlin_batumbakal@dlsu.edu.ph', '9509506767', '12578787');
INSERT INTO account values ('Ian Curtis', 'ian_curtis@dlsu.edu.ph', '9998887777', '12233444');
INSERT INTO account values ('Raphy Medina', 'raphael_medina@dlsu.edu.ph', '9776767676','12537543');
INSERT INTO account values ('Grace De Maria', 'grace_de_maria@dlsu.edu.ph', NULL,'11477773');

INSERT INTO operational_staff values ('sql4life','12578787');
INSERT INTO operational_staff values ('iLUVquery','12522333');
INSERT INTO operational_staff values ('DiElEsYu','11477773');

INSERT INTO system_user values ('student','12233444');
INSERT INTO system_user values ('student', '12537543');
INSERT INTO system_user values ('faculty', '12599361');

INSERT INTO ticket values ('1259936120261204', '2026-12-04',TRUE ,'ELECTRONICS', 'like a bright lime color', '14 inches model laptop', 'n/a', 'n/a', 'has dlsu merch stickers', '12599361', 'EP101');
INSERT INTO ticket values ('1259936120261123', '2026-11-23',FALSE ,'WALLET', ' dark leather brown', 'should be around 5x3 inches', 'n/a', 'n/a', 'leather wallet with picture of a dog inside', '12599361', 'ER209');
INSERT INTO ticket values ('1259936120260121', '2026-01-21',FALSE ,'MISCELLANEOUS', ' dark blue', 'n/a', 'n/a', 'shaped like a cube', 'squishy fidget toy', '12599361', 'ER209');
INSERT INTO ticket values ('1223344420261201', '2026-12-01',FALSE ,'BOTTLES', 'dlsu green', 'n/a', 'around 10 inches', 'circular with a unique round pattern', 'n/a', '12233444','MR412' );
INSERT INTO ticket values ('1253754320250906', '2025-09-06', TRUE, 'JEWELRY', 'n/a', 'n/a', 'n/a', 'n/a', 'silver ring with a date carved into it', '12537543', 'MP301');


INSERT INTO managed_ticket values ('1259936120260121', '12522333', '12599361');
INSERT INTO managed_ticket values ('1259936120261123', '12522333', '12599361');
INSERT INTO managed_ticket values ('1259936120261204', '12522333', '12599361');
INSERT INTO managed_ticket values ('1259936120260121', '11477773', '12599361');
INSERT INTO managed_ticket values ('1223344420261201', NULL, '12233444');
INSERT INTO managed_ticket values ('1253754320250906', '11477773', '12537543');

INSERT INTO item values ('000120261128','2026-11-28', TRUE, 'yellow sony vaio laptop', 'ELECTRONICS', 'yellow', '14 inch model', 'n/a', 'n/a', 'yellow laptop with dlsu stickers', 'n/a','EP101');
INSERT INTO item values ('000220261128','2026-11-28',  FALSE, 'blue squishy fidget toy', 'MISCELLANEOUS', 'blue', ' around 3x3 inches', 'n/a', 'n/a', 'n/a', 'n/a','ER209');
INSERT INTO item values ('000320261128','2026-11-28',  FALSE, 'umbrella pink', 'UMBRELLA', 'pink', '14 inch model', 'n/a', 'n/a', 'has polkadot design','John', 'MP200');
INSERT INTO item values ('000420261128','2026-11-28',  FALSE, 'blue aquaflask', 'BOTTLES', 'blue', 'n/a', '10 inches', 'n/a', 'yellow laptop with dlsu stickers', 'n/a','MR308');
INSERT INTO item values ('000120261121', '2026-11-21',FALSE, 'Brown Wallet', 'WALLET', 'brown', 'avg sized wallet', 'n/a', 'square', 'wallet was found at the bottom of a table', 'Jerry','ER209');
INSERT INTO item values ('000120250904','2025-09-04', TRUE, 'silver ring', 'JEWELRY', 'n/a', 'n/a', 'n/a', 'n/a', 'has a carved date outside and a name in cursive', 'Samantha in cursive','MP301');
INSERT INTO item values ('000220261118', '2026-11-18',FALSE, 'makeup bag', 'MISCELLANEOUS', 'gray', 'around 12 inches', 'n/a', 'n/a', 'notable amount of products inside', 'n/a','EP102');
