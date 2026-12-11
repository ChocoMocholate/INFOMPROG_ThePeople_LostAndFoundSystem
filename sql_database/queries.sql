/* Items before the date of a certain ticket */
USE lnf_schema;
SELECT item.item_name AS "Name", item.submission_date AS "Submission Date"
FROM item
where item.submission_date < (
    SELECT ticket.submission_date
    FROM ticket
    WHERE ticket.ticket_id = 1253754320250906 /* <ticket_id> */
);

/* Staff managing a certain ticket */
SELECT distinct account.name Name, account.account_id "Account ID", managed_ticket.ticket_id
FROM account
INNER JOIN operational_staff ON account.account_id = operational_staff.account_id
INNER JOIN managed_ticket ON account.account_id = managed_ticket.staff_id
WHERE managed_ticket.ticket_id = (
    SELECT ticket.ticket_id
    FROM ticket
    WHERE ticket.ticket_id = 1253754320250906
);


/* Number of Items found in each Location */
SELECT item.location_id, COUNT(item.location_id)
FROM item
INNER JOIN location on item.location_id = location.location_id
GROUP BY item.location_id;

/* Select tickets that are resolved/unresolved */
SELECT *
FROM ticket
WHERE ticket.is_resolved = <is_resolved>;


/* Tickets that don't have a staff yet involved */
SELECT ticket.ticket_id AS "Ticket ID", ticket.ticket_type AS "Ticket Type"
FROM ticket
INNER JOIN managed_ticket ON ticket.ticket_id = managed_ticket.ticket_id
WHERE managed_ticket.staff_id IS NULL;


/* The number of items per group */
SELECT COUNT(item_id) AS "Number of Items", item_type AS "Type of Item" FROM item
GROUP BY item_type;


/* List of found/unfound items per group */
SELECT item_name AS "Found Items" 
FROM item
WHERE is_found = 1;



SELECT item_name AS "Lost Items" 
FROM item
WHERE is_found = 0;