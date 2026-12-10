
# Write your MySQL query statement below
SELECT 
ROUND(100* SUM(MIN(order_date)=MIN(customer_pref_delivery_date)) OVER()/COUNT(*) OVER(),2)
AS immediate_percentage
FROM Delivery 
GROUP BY customer_id
LIMIT 1;