## Question 1 – Suppose we put all the functions inside the same service. Is this the recommended approach ? Please explain.

A better approach is to separate concerns as much as possible, in another version we could for example create a dedicated service file for each entity like (UserService, RoomService), and each service must contain the functions related to its responsibility, like create (setUser), update, delete, etc.

By separating responsibilities, the code becomes more readable and maintainable.

## Question 2 – In this design, we chose to have a function setRoom(..) that should not impact the previous bookings. What is another way ? What is your recommendation ? Please explain and justify.

To avoid impacting existing bookings, the room’s state should be stored at the time of booking and kept separate from the original Room entity. This allows bookings to retain accurate historical data even if the room is updated later.

A recommended solution is to introduce an intermediate entity (e.g. BookingRoom) that stores a snapshot of the room data linked to the booking. This way, the Room entity can evolve independently without affecting past bookings.

Another possible but less recommended approach would be to prevent updates to a room once it has been used in a booking. While this could work in limited cases, it reduces flexibility and scalability.

## Screen of the results

![Alt text](/screenshots/results.png)
