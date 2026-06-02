How did you achieve functional cohesion? Which routines did you extract?

Functional cohesion was achieved by ensuring each routine performs exactly one specific task. I extracted four routines : calculateOrderSum handles only array iteration and math; determineDiscountRate acts as a lookup for pricing rules; formatGreetingMessage is strictly responsible for string building ; and sendEmailNotification isolates external output. The main processCustomerOrder routine now acts as a sequential orchestrator, passing the output of one functional step into the next.  


What parameter passing issues did you encounter (e.g., d modified but not returned)?\

In the original code, the double d was passed by value. The routine attempted to update it at the end (d = total;), but this only modified the local copy of the parameter, failing to update the original variable in the caller's scope. To fix this, I changed the routine to return the computed finalTotal so the caller can update their own variable.  


How would the d update behave differently if the language used pass-by-value-result?

If Java used pass-by-value-result, a copy of the caller's variable would be passed into the routine ("copy-in"). The local assignment d = total; would update this local copy. Crucially, when the routine finishes, the final value of this local d would be copied back out to the actual parameter in the caller's scope ("copy-out"). Therefore, the original variable in the caller's scope would be successfully updated to the new total.  
