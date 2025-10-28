-- MPG-28828 (POINT 1) FIX
-- PLEASE TAKE A BACKUP OF GTP_PARAM_DATA TABLE BEFORE RUNNING BELOW SCRIPTS
 update GTP_PARAM_DATA set DATA_1='PA' where PARM_ID='P347' and KEY_1 in ('BG','BR','EC','EL','IC','LC','SG','TF');

-- MPG-28828 (POINT 3) FIX
update GTP_PARAM_DATA set DATA_1='townName,country', DATA_2 = 'townName,country,streetName,postCode,districtName,countrySubDiv' , DATA_3 ='department,subDepartment,buildingNumber,buildingName,floor,postBox,room,townLocation'  where parm_id ='P608';

commit;