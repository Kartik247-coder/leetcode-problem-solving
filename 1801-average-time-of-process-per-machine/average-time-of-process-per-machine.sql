# Write your MySQL query statement below
select machine_id,ROUND(SUM(time)/count(process_id),3) as processing_time
from(
select t1.machine_id,t1.process_id,(t1.timestamp-t2.timestamp) as time
from activity as t1
left join activity as t2
on t1.machine_id=t2.machine_id
and t1.process_id=t2.process_id
where t1.activity_type='end'
and t2.activity_type='start'
) as t
group by machine_id