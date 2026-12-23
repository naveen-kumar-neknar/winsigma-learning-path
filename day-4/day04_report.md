# day 4 notes

I added checks for the customer name and email. I also changed the customer list so I can search by name or email and ask for a page.

The list comes back in id order. Page starts at 0 and size can be 1 to 100. I kept it simple because the data is still just in a list for now.

I added one response shape for normal results and errors. When I try a blank name or a bad email it should say 400. A customer id that isnt there should say 404.

I ran `mvn clean test` after the changes. It passed: 5 tests, no failures. I also opened the Postman file as JSON and it loaded with 6 requests.

Postman file: `postman/customer_api_day4.postman_collection.json`

