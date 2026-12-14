-- Write your query below
select customer_id, customer_name
from customers
where customer_id in (select customer_id from orders where product_name ='A')
AND customer_id IN (SELECT customer_id FROM orders WHERE product_name = 'B')
AND customer_id NOT IN (SELECT customer_id FROM orders WHERE product_name = 'C')
order by customer_name;