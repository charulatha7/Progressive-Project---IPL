export class TicketBooking {
  constructor(
    public bookingId: number,
    public email: string,
    public matchId: number,
    public numberOfTickets: number
  ) {}

  displayInfo(): void {
    console.log("Booking ID: "+this.bookingId);
    console.log("Email: "+ this.email);
    console.log("Number of Tickets: "+ this.numberOfTickets);
  }
}